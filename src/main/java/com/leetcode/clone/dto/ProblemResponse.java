package com.leetcode.clone.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ProblemResponse {
    private Long id;
    private String title;
    private String slug;
    private String difficulty;
    private String topic;
    private List<TestCase> testCases; // Can be null

}
