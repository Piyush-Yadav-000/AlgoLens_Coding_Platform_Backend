package com.leetcode.clone.dto;

import lombok.Data;

import java.util.List;

@Data
public class CodeQualityResponse {
    private double readability;
    private double naming;
    private double convention;
    private double indentation;
    private double maintainability;
    private double overallScore;
    private List<String> strengths;
    private List<String> issues;
    private List<String> suggestions;
}