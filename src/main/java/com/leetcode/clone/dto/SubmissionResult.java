package com.leetcode.clone.dto;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class SubmissionResult {
    private String status; // "Accepted", "Wrong Answer", "Compile Error", "Time Limit Exceeded"
    private double runtime; // ms
    private long memory; // KB
    private List<TestCaseResult> testCases;
    private String codeOutput;
    private String errorMessage;
    private String stdout;
    private String stderr;
}