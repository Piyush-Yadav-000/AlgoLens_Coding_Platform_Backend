package com.leetcode.clone.dto;

import lombok.Data;

// Request DTO
@Data
public class LeetCodeSubmitRequest {
    private String code;
    private String language;
}
