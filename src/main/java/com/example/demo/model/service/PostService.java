package com.example.demo.model.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.domain.Member;
import com.example.demo.model.domain.Post;
import com.example.demo.model.dto.PostForm;
import com.example.demo.model.repository.MemberRepository;
import com.example.demo.model.repository.PostRepository;
import com.example.demo.model.repository.EnrollmentRepository;

@Service // 게시판 서비스
public class PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired // [11주차] 단계 2 : 업로드 파일 저장소 (제공 코드)
    private FileStore fileStore;

    public List<Post> findAll() { // 전체 목록 (최신 글이 위로)
        return postRepository.findAll(
            Sort.by(Sort.Direction.DESC, "id")
        );
    }

    public Post write(PostForm form, String username) {
        // 글쓰기 (작성자 = 로그인한 회원)
        validate(form);

        Member author = memberRepository.findByUsername(username)
            .orElseThrow(() ->
                new IllegalArgumentException("회원이 존재하지 않습니다.")
            );

        Post post = new Post();
        post.setTitle(form.getTitle().trim());
        post.setContent(form.getContent());
        post.setAuthor(author);
        post.setCreatedAt(LocalDateTime.now());
        post.setUpdatedAt(LocalDateTime.now());
        post.setCapacity(form.getCapacity());
        post.setPosterFile(fileStore.save(form.getPoster())); // [11주차] 단계 2 : 포스터 저장 → 파일 이름 (없으면 null)    

        return postRepository.save(post); // INSERT
    }

    private void validate(PostForm form) {
        // 빈 값 검사
        if (form.getTitle() == null || form.getTitle().isBlank()
                || form.getContent() == null || form.getContent().isBlank()) {
            throw new IllegalArgumentException(
                "제목과 내용을 모두 입력하세요."
            );
        }

        if (form.getTitle().trim().length() > 100) {
            throw new IllegalArgumentException(
                "제목은 100자까지 입력할 수 있습니다."
            );
        }

        // [11주차] 단계 1 : 모집 인원은 1~100명
        if (form.getCapacity() != null && (form.getCapacity() < 1 || form.getCapacity() > 100)) {
            throw new IllegalArgumentException("모집 인원은 1~100명으로 입력하세요.");
        }
    }

    // [11주차] 단계 3 : 바구니에 담긴 글들 (번호 목록으로 한 번에)
    public List<Post> findAllById(Collection<Long> ids) {
        return postRepository.findAllById(ids); // SELECT ... WHERE id IN (?, ?, ?)
    }

    public Post findById(Long id) { // 글 1개 조회 (없으면 404)
        return postRepository.findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "글이 존재하지 않습니다."
                )
            );
    }

    // 한 페이지에 보여 줄 글 수
    public static final int PAGE_SIZE = 10;

    // [10주차] 검색어와 검색 범위를 적용한 페이지 목록
    public Page<Post> findPage(String keyword, String type, int page) {
        PageRequest pageable = PageRequest.of(
            Math.max(page, 0),
            PAGE_SIZE,
            Sort.by(Sort.Direction.DESC, "id")
        );

        if (keyword == null || keyword.isBlank()) {
            return postRepository.findAll(pageable);
        }

        if ("writer".equals(type)) {
            return postRepository.searchByWriter(keyword.trim(), pageable);
        }
        return postRepository.search(keyword.trim(), pageable);
    }

    public Page<Post> findPageByAuthor(String username, int page) {
        PageRequest pageable = PageRequest.of(
                Math.max(page, 0),
                PAGE_SIZE,
                Sort.by(Sort.Direction.DESC, "id"));
        return postRepository.findByAuthor_Username(username, pageable);
    }

    @Transactional
    public Post read(Long id) {
        Post post = findById(id);
        post.setViewCount(post.getViewCount() + 1);
        return post;
    }
    
    public Post findForEdit(Long id) { // 수정 화면에 보여 줄 글 (본인 글만)
        Post post = findById(id);
        checkWriter(post); // 본인 글인지 확인
        return post;
    }

    public Post edit(Long id, PostForm form) { // 글 수정
        Post post = findForEdit(id);
        validate(form);

        post.setTitle(form.getTitle().trim());
        post.setContent(form.getContent());
        post.setUpdatedAt(LocalDateTime.now());

        return postRepository.save(post); // UPDATE
    }

    public void delete(Long id) { // 글 삭제 (본인 또는 관리자)
        Post post = findById(id);
        if (!isAdmin()) checkWriter(post); // 관리자는 누구 글이든 삭제 가능
        if (post.isRecruit() && enrollmentRepository.existsByPost(post)) {
            throw new IllegalArgumentException("신청자가 있는 모집글은 삭제할 수 없습니다.");
        }
        postRepository.delete(post);
        fileStore.delete(post.getPosterFile()); // [11주차 연습문제] 글 삭제 후 포스터 파일도 정리
    }

    private void checkWriter(Post post) { // 로그인한 사람이 글쓴이인지 확인
        String loginUsername = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        if (!post.getAuthor().getUsername().equals(loginUsername)) {
            throw new AccessDeniedException("본인이 쓴 글만 수정·삭제할 수 있습니다.");
        }
    }

    private boolean isAdmin() { // 로그인한 사람이 관리자인지 확인
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }
}
