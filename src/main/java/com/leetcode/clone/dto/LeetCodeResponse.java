package com.leetcode.clone.dto;

import lombok.Data;
import java.util.List;

@Data
public class LeetCodeResponse {
    private String status;           // "Accepted", "Wrong Answer", "Compile Error"
    private String runtime;          // "2 ms"
    private String memory;           // "42.3 MB"
    private List<TestResult> testcases;
    private String codeOutput;
}