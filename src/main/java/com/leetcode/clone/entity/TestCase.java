package com.leetcode.clone.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "test_cases")
@Data
public class TestCase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long problemId;
    private String testName;
    private String inputJson;
    private String expectedOutput;
    private Boolean isPublic = true; // Hidden from users
}
