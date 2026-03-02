package com.leetcode.clone.dto;

import lombok.Data;

@Data
public class TestCaseResult {
    private String testCase;
    private String expected;
    private String output;
    private String status; // "Passed", "Failed"
}
