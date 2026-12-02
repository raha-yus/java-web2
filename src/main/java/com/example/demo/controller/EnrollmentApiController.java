package com.example.demo.controller;

import java.security.Principal;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.service.EnrollmentService;

@RestController // [13주차] 단계 1 : 신청 API
@RequestMapping("/api/enrollments")
public class EnrollmentApiController {

    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping
    public Map<String, Object> enroll(
            @RequestParam List<Long> postIds,
            Principal principal) {

        int count = enrollmentService.confirm(
                principal.getName(), postIds);

        return Map.of(
                "username", principal.getName(),
                "message", count + "개 모집글 신청이 확정되었습니다."
        );
    }
}