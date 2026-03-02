package com.leetcode.clone.dto;

import lombok.Data;

@Data
public class TestResult {
    private int testcase;            // 1, 2, 3...
    private String expected;         // "[0,1]"
    private String output;           // "[0,1]"
    private String status;           // "✅ Accepted", "❌ Wrong Answer"
}