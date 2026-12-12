package com.leetcode.clone.controller;

import com.leetcode.clone.dto.CodeQualityRequest;
import com.leetcode.clone.dto.CodeQualityResponse;
import com.leetcode.clone.service.CodeQualityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/code-quality")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class CodeQualityController {


    private final CodeQualityService codeQualityService;

    @PostMapping("/score")
    public ResponseEntity<?> scoreCode(@RequestBody CodeQualityRequest request) {
        try {
            CodeQualityResponse response = codeQualityService.analyze(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to analyze code: " + e.getMessage());
        }
    }
}
