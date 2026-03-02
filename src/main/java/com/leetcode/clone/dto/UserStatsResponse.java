package com.leetcode.clone.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserStatsResponse {
    private String username;
    private int totalSolved;
    private int totalSubmissions;
    private int acceptanceRate;
    private int totalProblems;
    private String streak;

    // ✅ NEW: Simple constructor for UserService
    public UserStatsResponse(int solved, int submissions, int rate) {
        this.totalSolved = solved;
        this.totalSubmissions = submissions;
        this.acceptanceRate = rate;
    }
}
