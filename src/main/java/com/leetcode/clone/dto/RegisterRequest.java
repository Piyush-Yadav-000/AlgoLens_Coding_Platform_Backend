package com.leetcode.clone.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username, email, password;
}