package com.leetcode.clone.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.leetcode.clone.dto.TestCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;  // ✅ ADD THIS
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j  // ✅ ADD THIS
public class TestCaseParser {

    private final ObjectMapper objectMapper;

    public List<TestCase> parseTestCases(String testCasesJson) {
        if (testCasesJson == null || testCasesJson.trim().isEmpty()) {
            log.warn("No test cases JSON provided");
            return List.of();
        }

        try {
            // Clean escaped JSON from database
            String cleanJson = testCasesJson.replace("\\\"", "\"")
                    .replace("\\\\", "\\");

            log.info("Parsing JSON: {}", cleanJson.substring(0, Math.min(100, cleanJson.length())));

            List<TestCase> testCases = objectMapper.readValue(cleanJson,
                    new TypeReference<List<TestCase>>() {});

            log.info("✅ Successfully parsed {} test cases", testCases.size());
            return testCases;
        } catch (Exception e) {
            log.error("❌ JSON parse failed: {}", testCasesJson, e);
            return List.of();
        }
    }
}
