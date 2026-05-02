package com.leetcode.clone.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "problems")
@Data
public class Problem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title, slug, difficulty, topic, description, functionSignature;
    private String returnType; // "boolean", "int[]", "String", "void"

    @Column(columnDefinition = "TEXT")
    private String testCasesJson; // [{"input": {...}, "expected": "..."}]

    @Column(columnDefinition = "TEXT")
    private String starterCode; // Pre-filled function template

    @Column(columnDefinition = "TEXT")
    private String examplesJson;   // [{ "input": "...", "output": "...", "explanation": "..." }]

    @Column(columnDefinition = "TEXT")
    private String constraints;

    private Boolean solved = false;
    // ✅ ADD THESE FIELDS:
    @Column(name = "acceptance_rate")
    private Double acceptanceRate;
}

