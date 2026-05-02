package com.leetcode.clone.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

// Add starterCode field to ProblemDetailResponse.java
@Data
@Builder
@AllArgsConstructor
public class ProblemDetailResponse {
    private Long id;
    private String title;
    private String slug;
    private String difficulty;
    private String description;
    private String functionSignature;
    private String starterCode;      // ✅ NEW: LeetCode template
    private String testCasesJson;
    private Long totalTestCases;
    private Long publicTestCases;
    private Double acceptanceRate;

    private String examplesJson;
    private String constraints;
}
