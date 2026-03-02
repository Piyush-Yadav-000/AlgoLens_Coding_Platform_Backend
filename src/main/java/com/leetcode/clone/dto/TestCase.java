package com.leetcode.clone.dto;

import lombok.Data;
import java.util.List;

@Data
public class TestCase {
    private String name;
    private String input;           // Single input for simple problems
    private String inputType;       // "string", "int_array", "int"
    private String methodName;      // "isPalindrome", "twoSum"
    private String returnType;      // "boolean", "int[]"
    private String expectedOutput;  // 🔥 ACTUAL expected console output
}
