package com.leetcode.clone.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SubmissionResponse {
    private Long id;
    private Long problemId;
    private String status;        // "AC", "WA", etc.
    private String language;
    private Double cpuTime;
    private Long memory;
    private LocalDateTime submittedAt;
    private String testResults;
}
