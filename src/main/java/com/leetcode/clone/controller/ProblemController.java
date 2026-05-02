//package com.leetcode.clone.controller;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.leetcode.clone.dto.ProblemDetailResponse;
//import com.leetcode.clone.dto.ProblemResponse;
//import com.leetcode.clone.dto.TestCaseResponse;
//import com.leetcode.clone.entity.Problem;
//import com.leetcode.clone.entity.TestCase;
//import com.leetcode.clone.repository.ProblemRepository;
//import com.leetcode.clone.repository.TestCaseRepository;
//import com.leetcode.clone.service.ProblemService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@RestController
//@RequestMapping("/api/problems")
//@RequiredArgsConstructor
//public class ProblemController {
//
//    private final ProblemService problemService;
//    private final ProblemRepository problemRepo;        // ✅ Fixed injection
//    private final TestCaseRepository testCaseRepo;      // ✅ Fixed injection
//
//    // ✅ SINGLE endpoint - ALL problems with optional filters
//    @GetMapping
//    public ResponseEntity<List<ProblemResponse>> getAllProblems(
//            @RequestParam(required = false) String difficulty,
//            @RequestParam(required = false) String topic) {
//        return ResponseEntity.ok(problemService.getAllProblems(difficulty, topic));
//    }
//
//    // ✅ FIXED: Single endpoint - Problem by ID + TestCases support
//    @GetMapping("/{id}")
//    public ResponseEntity<ProblemDetailResponse> getProblemById(@PathVariable Long id) {
//        ProblemDetailResponse response = problemService.getProblemDetailById(id);
//        return ResponseEntity.ok(response);
//    }
//
//    // ✅ Problem by slug
//    @GetMapping("/slug/{slug}")
//    public ResponseEntity<ProblemDetailResponse> getProblemBySlug(@PathVariable String slug) {
//        return ResponseEntity.ok(problemService.getProblemDetailBySlug(slug));
//    }
//
//    // ✅ Problems by difficulty
//    @GetMapping("/difficulty/{difficulty}")
//    public ResponseEntity<List<ProblemResponse>> getProblemsByDifficulty(@PathVariable String difficulty) {
//        return ResponseEntity.ok(problemService.getProblemsByDifficulty(difficulty));
//    }
//
//    // ✅ Problems by topic
//    @GetMapping("/topic/{topic}")
//    public ResponseEntity<List<ProblemResponse>> getProblemsByTopic(@PathVariable String topic) {
//        return ResponseEntity.ok(problemService.getProblemsByTopic(topic));
//    }
//
//    @GetMapping("/{id}/testcases")
//    public ResponseEntity<List<TestCaseResponse>> getTestCases(@PathVariable Long id) {
//        List<TestCase> testCases = testCaseRepo.findByProblemIdAndIsPublicTrue(id);
//
//        // ✅ ULTRA SIMPLE: Direct mapping - NO JSON parsing!
//        List<TestCaseResponse> response = testCases.stream()
//                .map(tc -> TestCaseResponse.builder()
//                        .id(tc.getId())
//                        .testName(tc.getTestName())
//                        .input(tc.getInputJson())  // ✅ Raw inputJson to frontend
//                        .expectedOutput(tc.getExpectedOutput())
//                        .explanation(tc.getTestName())
//                        .build()
//                )
//                .collect(Collectors.toList());
//
//        return ResponseEntity.ok(response);
//    }
//
//
//    // ✅ Helper method to map TestCase to frontend-friendly response
//    // ✅ FIXED Controller method - Replace ENTIRE method
//    private TestCaseResponse mapToTestCaseResponse(TestCase tc) {
//        String formattedInput;
//
//        try {
//            if (tc.getInputJson() != null && !tc.getInputJson().trim().isEmpty()) {
//                // ✅ SIMPLIFIED: Just pretty-print existing JSON
//                formattedInput = new ObjectMapper()
//                        .writerWithDefaultPrettyPrinter()
//                        .writeValueAsString(tc.getInputJson());
//            } else {
//                formattedInput = "{}";
//            }
//        } catch (Exception e) {
//            // ✅ ULTIMATE FALLBACK: Return raw inputJson as-is
//            formattedInput = tc.getInputJson() != null ? tc.getInputJson() : "{}";
//            System.err.println("TestCase JSON format error: " + tc.getId() + ", raw: " + tc.getInputJson());
//        }
//
//        return TestCaseResponse.builder()
//                .id(tc.getId())
//                .testName(tc.getTestName())
//                .input(formattedInput)  // ✅ Frontend expects 'input' field
//                .expectedOutput(tc.getExpectedOutput())
//                .explanation(tc.getTestName())
//                .build();
//    }
//
//
//}



package com.leetcode.clone.controller;

import com.leetcode.clone.dto.ProblemDetailResponse;
import com.leetcode.clone.dto.ProblemResponse;
import com.leetcode.clone.dto.TestCaseResponse;
import com.leetcode.clone.entity.TestCase;
import com.leetcode.clone.repository.TestCaseRepository;
import com.leetcode.clone.service.ProblemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/problems")
@RequiredArgsConstructor
public class ProblemController {

    private final ProblemService problemService;
    private final TestCaseRepository testCaseRepo;

    @GetMapping
    public ResponseEntity<List<ProblemResponse>> getAllProblems(
            @RequestParam(required = false) String difficulty,
            @RequestParam(required = false) String topic) {
        return ResponseEntity.ok(problemService.getAllProblems(difficulty, topic));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProblemDetailResponse> getProblemById(@PathVariable Long id) {
        return ResponseEntity.ok(problemService.getProblemDetailById(id));
    }

    @GetMapping("/slug/{slug}")
    public ResponseEntity<ProblemDetailResponse> getProblemBySlug(@PathVariable String slug) {
        return ResponseEntity.ok(problemService.getProblemDetailBySlug(slug));
    }

    @GetMapping("/difficulty/{difficulty}")
    public ResponseEntity<List<ProblemResponse>> getProblemsByDifficulty(@PathVariable String difficulty) {
        return ResponseEntity.ok(problemService.getProblemsByDifficulty(difficulty));
    }

    @GetMapping("/topic/{topic}")
    public ResponseEntity<List<ProblemResponse>> getProblemsByTopic(@PathVariable String topic) {
        return ResponseEntity.ok(problemService.getProblemsByTopic(topic));
    }

    @GetMapping("/{id}/testcases")
    public ResponseEntity<List<TestCaseResponse>> getTestCases(@PathVariable Long id) {
        List<TestCase> testCases = testCaseRepo.findByProblemIdAndIsPublicTrue(id);

        List<TestCaseResponse> response = testCases.stream()
                .map(tc -> TestCaseResponse.builder()
                        .id(tc.getId())
                        .testName(tc.getTestName())
                        .input(tc.getInputJson())
                        .expectedOutput(tc.getExpectedOutput())
                        .explanation(tc.getTestName())
                        .build())
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }
}