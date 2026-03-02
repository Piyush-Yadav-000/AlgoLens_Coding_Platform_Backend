package com.leetcode.clone.controller;

import com.leetcode.clone.dto.SubmissionResponse;
import com.leetcode.clone.dto.UserStatsResponse;
import com.leetcode.clone.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // ✅ KEEP for admin/debug (userId = username like "piyush")
    @GetMapping("/{userId}/submissions")
    public ResponseEntity<List<SubmissionResponse>> getUserSubmissions(@PathVariable String userId) {
        List<SubmissionResponse> submissions = userService.getUserSubmissions(userId);
        return ResponseEntity.ok(submissions);
    }

    @GetMapping("/{userId}/stats")
    public ResponseEntity<UserStatsResponse> getUserStats(@PathVariable String userId) {
        UserStatsResponse stats = userService.getUserStats(userId);
        return ResponseEntity.ok(stats);
    }

    // ✅ FRONTEND USES THESE (JWT auth → username)
    @GetMapping("/stats")
    public ResponseEntity<UserStatsResponse> getCurrentUserStats(Authentication auth) {
        String username = auth.getName();  // "piyush", "guest"
        UserStatsResponse stats = userService.getUserStatsByUsername(username);
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/submissions")
    public ResponseEntity<List<SubmissionResponse>> getCurrentUserSubmissions(Authentication auth) {
        String username = auth.getName();  // "piyush", "guest"
        List<SubmissionResponse> submissions = userService.getUserSubmissionsByUsername(username);
        return ResponseEntity.ok(submissions);
    }
}
