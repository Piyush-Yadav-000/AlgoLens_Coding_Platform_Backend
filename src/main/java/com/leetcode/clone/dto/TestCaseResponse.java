package com.leetcode.clone.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TestCaseResponse {
    private Long id;
    private String testName;
    private String input;
    private String expectedOutput;
    private String explanation;
}
