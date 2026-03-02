package com.leetcode.clone.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "submissions")
@Data
public class Submission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String userId;
    private Long problemId;
    @Column(columnDefinition = "TEXT", length = 65535)  // Increased size
    private String userCode;
    private String language;
    private String status; // AC, WA, TLE, MLE
    private Double cpuTime;
    private Long memory;
    @Column(columnDefinition = "LONGTEXT")  // For testResults
    private String testResults;
    private LocalDateTime submittedAt;


    @Column(columnDefinition = "TEXT")
    private String detailedTestResults;  // NEW: JSON with expected/actual

    @Column(columnDefinition = "TEXT")
    private String testResultsSummary;   // NEW: Human readable summary

    @PrePersist
    protected void onCreate() {
        submittedAt = LocalDateTime.now();
    }
}
