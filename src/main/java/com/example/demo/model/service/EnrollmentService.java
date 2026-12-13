package com.example.demo.model.service;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.TreeSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.access.AccessDeniedException;

import com.example.demo.model.dto.SeatMessage;
import com.example.demo.model.dto.Notification;
import com.example.demo.model.domain.Enrollment;
import com.example.demo.model.domain.Member;
import com.example.demo.model.domain.Post;
import com.example.demo.model.repository.EnrollmentRepository;
import com.example.demo.model.repository.MemberRepository;
import com.example.demo.model.repository.PostRepository;

@Service // [11주차] 단계 4 : 신청 서비스
public class EnrollmentService {
    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    // 내 신청 내역
    public List<Enrollment> findMine(String username) {
        return enrollmentRepository.findByMember_UsernameOrderByIdDesc(username);
    }

    // 단계 4 : 바구니의 모집글을 한 번에 신청 확정
    @Transactional // 단계 5 : 하나라도 실패하면 모두 취소 (롤백)
    public int confirm(String username, Collection<Long> postIds) {
        if (postIds.isEmpty()) {
            throw new IllegalStateException("바구니가 비어 있습니다.");
        }

        Member member = memberRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("회원이 존재하지 않습니다."));

        TreeSet<Long> orderedPostIds = new TreeSet<>(postIds);
        for (Long postId : orderedPostIds) {
            Post post = postRepository.findByIdForUpdate(postId)
                .orElseThrow(() -> new IllegalStateException("삭제된 모집글이 바구니에 있습니다."));

            if (enrollmentRepository.existsByMemberAndPost(member, post)) {
                throw new IllegalStateException("이미 신청한 모집글입니다 : " + post.getTitle());
            }

            if (post.isFull()) { // 담을 때는 자리가 있었지만, 그사이 마감됐을 수 있다
                throw new IllegalStateException("정원이 마감되었습니다 : " + post.getTitle());
            }

            if (!post.isRecruit()) {
                throw new IllegalStateException("모집글이 아닙니다 : " + post.getTitle());
            }

            Enrollment enrollment = new Enrollment();
            enrollment.setMember(member);
            enrollment.setPost(post);
            enrollment.setCreatedAt(LocalDateTime.now());
            try {
                enrollmentRepository.save(enrollment);
            } catch (DataIntegrityViolationException e) {
                throw new IllegalStateException(
                        "이미 신청한 모집글입니다 : " + post.getTitle());
            }

            post.setAppliedCount(post.getAppliedCount() + 1);
            postRepository.save(post);                 // ② UPDATE 신청 인원 + 1 (남은 자리 - 1)
            // [12주차] 단계 3 : 이벤트 발행
            eventPublisher.publishEvent(SeatMessage.from(post));
            
            String writer = post.getAuthor().getUsername();

            if (!writer.equals(username)) {
                eventPublisher.publishEvent(new Notification(
                        writer,
                        member.getName() + "님이 '" + post.getTitle()
                                + "' 에 신청했습니다. ("
                                + post.getAppliedCount() + "/"
                                + post.getCapacity() + ")",
                        post.getId()
                ));
            }
        }
        return orderedPostIds.size();
    }

    @Transactional
    public void cancel(Long enrollmentId, String username) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "신청 내역이 존재하지 않습니다."));

        if (!enrollment.getMember().getUsername().equals(username)) {
            throw new AccessDeniedException("본인의 신청만 취소할 수 있습니다.");
        }

        Post post = postRepository.findByIdForUpdate(enrollment.getPost().getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "모집글이 존재하지 않습니다."));

        post.setAppliedCount(Math.max(0, post.getAppliedCount() - 1));
        enrollmentRepository.delete(enrollment);

        eventPublisher.publishEvent(SeatMessage.from(post));

        String writer = post.getAuthor().getUsername();
        if (!writer.equals(username)) {
            eventPublisher.publishEvent(new Notification(
                    writer,
                    enrollment.getMember().getName() + "님이 '" + post.getTitle()
                            + "' 신청을 취소했습니다. ("
                            + post.getAppliedCount() + "/" + post.getCapacity() + ")",
                    post.getId()));
        }
    }
}