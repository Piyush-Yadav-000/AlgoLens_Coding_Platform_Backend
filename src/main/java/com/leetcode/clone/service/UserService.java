package com.leetcode.clone.service;

import com.leetcode.clone.dto.SubmissionResponse;
import com.leetcode.clone.dto.UserStatsResponse;
import com.leetcode.clone.entity.Submission;
import com.leetcode.clone.entity.User;
import com.leetcode.clone.repository.SubmissionRepository;
import com.leetcode.clone.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final SubmissionRepository submissionRepository;
    private final PasswordEncoder passwordEncoder;

    public User registerUser(String username, String email, String password) {
        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Username already exists");
        }
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .username(username)
                .email(email)
                .password(passwordEncoder.encode(password))
                .role("USER")
                .build();

        return userRepository.save(user);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ✅ userId = username ("piyush", "guest")
    public UserStatsResponse getUserStats(String userId) {
        List<Submission> submissions = submissionRepository.findByUserIdOrderBySubmittedAtDesc(userId);

        long solved = submissions.stream()
                .filter(s -> "AC".equals(s.getStatus()))
                .mapToLong(s -> 1)
                .sum();

        long totalSubs = submissions.size();
        int rate = totalSubs > 0 ? (int)((solved * 100) / totalSubs) : 0;

        return UserStatsResponse.builder()
                .totalSolved((int)solved)
                .totalSubmissions((int)totalSubs)
                .acceptanceRate(rate)
                .build();
    }

    public List<SubmissionResponse> getUserSubmissions(String userId) {
        return submissionRepository.findByUserIdOrderBySubmittedAtDesc(userId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ NEW: Auth-based methods (username from JWT)
    public UserStatsResponse getUserStatsByUsername(String username) {
        List<Submission> submissions = submissionRepository.findByUserIdOrderBySubmittedAtDesc(username);

        long solved = submissions.stream()
                .filter(s -> "AC".equals(s.getStatus()))
                .mapToLong(s -> 1)
                .sum();

        long totalSubs = submissions.size();
        int rate = totalSubs > 0 ? (int)((solved * 100) / totalSubs) : 0;

        return UserStatsResponse.builder()
                .username(username)
                .totalSolved((int)solved)
                .totalSubmissions((int)totalSubs)
                .acceptanceRate(rate)
                .build();
    }

    public List<SubmissionResponse> getUserSubmissionsByUsername(String username) {
        return submissionRepository.findByUserIdOrderBySubmittedAtDesc(username)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private SubmissionResponse toResponse(Submission submission) {
        SubmissionResponse response = new SubmissionResponse();
        response.setId(submission.getId());
        response.setProblemId(submission.getProblemId());
        response.setStatus(submission.getStatus());
        response.setLanguage(submission.getLanguage());
        response.setCpuTime(submission.getCpuTime());
        response.setMemory(submission.getMemory());
        response.setSubmittedAt(submission.getSubmittedAt());
        response.setTestResults(submission.getTestResults());
        return response;
    }
}
