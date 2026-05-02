package com.leetcode.clone.dto;

import lombok.Data;

@Data
public class CodeQualityRequest {
    private String code;
    private String language;
    private Long problemId;
}