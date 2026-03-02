package com.leetcode.clone.controller;

import com.leetcode.clone.dto.LeetCodeResponse;
import com.leetcode.clone.dto.LeetCodeSubmitRequest;
import com.leetcode.clone.service.SubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping("/submit/{problemId}")
    public ResponseEntity<LeetCodeResponse> submitCode(
            @PathVariable Long problemId,
            @RequestBody LeetCodeSubmitRequest request,
            Authentication authentication) {  // ✅ JWT Authentication

        // Extract userId from JWT token
        String userId = "guest";  // default
        if (authentication != null && authentication.getName() != null) {
            userId = authentication.getName();  // username/email from JWT
        }

        LeetCodeResponse result = submissionService.executeAndJudge(
                problemId,
                request.getCode(),
                request.getLanguage(),
                userId
        );
        return ResponseEntity.ok(result);
    }
}
