package com.leetcode.clone.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Schema;
import com.leetcode.clone.dto.CodeQualityRequest;
import com.leetcode.clone.dto.CodeQualityResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CodeQualityService {

    private final Client geminiClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${gemini.model}")
    private String model;

    public CodeQualityResponse analyze(CodeQualityRequest request) throws Exception {
        double indentationScore = calculateIndentationScore(request.getCode());
        double namingRulePenalty = calculateNamingPenalty(request.getCode());

        String prompt = buildPrompt(request, indentationScore, namingRulePenalty);

        Schema schema = Schema.builder()
                .type("object")
                .properties(Map.of(
                        "readability", Schema.builder().type("number").build(),
                        "naming", Schema.builder().type("number").build(),
                        "convention", Schema.builder().type("number").build(),
                        "indentation", Schema.builder().type("number").build(),
                        "maintainability", Schema.builder().type("number").build(),
                        "strengths", Schema.builder()
                                .type("array")
                                .items(Schema.builder().type("string").build())
                                .build(),
                        "issues", Schema.builder()
                                .type("array")
                                .items(Schema.builder().type("string").build())
                                .build(),
                        "suggestions", Schema.builder()
                                .type("array")
                                .items(Schema.builder().type("string").build())
                                .build()
                ))
                .required(List.of(
                        "readability",
                        "naming",
                        "convention",
                        "indentation",
                        "maintainability",
                        "strengths",
                        "issues",
                        "suggestions"
                ))
                .build();

        GenerateContentConfig config = GenerateContentConfig.builder()
                .responseMimeType("application/json")
                .responseSchema(schema)
                .build();

        GenerateContentResponse response =
                geminiClient.models.generateContent(model, prompt, config);

        CodeQualityResponse aiResponse =
                objectMapper.readValue(response.text(), CodeQualityResponse.class);

        aiResponse.setIndentation(clampScore((aiResponse.getIndentation() + indentationScore) / 2.0));
        aiResponse.setNaming(clampScore(aiResponse.getNaming() - namingRulePenalty));

        double finalScore = (
                aiResponse.getReadability() * 0.25 +
                        aiResponse.getNaming() * 0.20 +
                        aiResponse.getConvention() * 0.20 +
                        aiResponse.getIndentation() * 0.15 +
                        aiResponse.getMaintainability() * 0.20
        );

        aiResponse.setOverallScore(roundToOneDecimal(clampScore(finalScore)));
        aiResponse.setReadability(roundToOneDecimal(clampScore(aiResponse.getReadability())));
        aiResponse.setNaming(roundToOneDecimal(clampScore(aiResponse.getNaming())));
        aiResponse.setConvention(roundToOneDecimal(clampScore(aiResponse.getConvention())));
        aiResponse.setIndentation(roundToOneDecimal(clampScore(aiResponse.getIndentation())));
        aiResponse.setMaintainability(roundToOneDecimal(clampScore(aiResponse.getMaintainability())));

        return aiResponse;
    }

    private String buildPrompt(CodeQualityRequest request, double indentationScore, double namingPenalty) {
        return """
                You are a strict code quality reviewer.

                Score the submitted code from 0 to 10 in these categories:
                - readability
                - naming
                - convention
                - indentation
                - maintainability

                Rules:
                - Be strict and consistent.
                - 10 means excellent production-quality code.
                - 5 means average student code.
                - 0-3 means poor quality.
                - Consider the language before judging conventions.
                - Do not reward incorrect or messy formatting.
                - Return only valid JSON matching the schema.

                Additional deterministic signals from backend:
                - indentation baseline score: %s
                - naming penalty detected: %s

                Language:
                %s

                Code:
                %s
                """.formatted(indentationScore, namingPenalty, request.getLanguage(), request.getCode());
    }

    private double calculateIndentationScore(String code) {
        if (code == null || code.isBlank()) return 0.0;

        String[] lines = code.split("\n");
        int goodLines = 0;
        int checkedLines = 0;

        for (String line : lines) {
            if (line.trim().isEmpty()) continue;
            checkedLines++;

            int leadingSpaces = countLeadingSpaces(line);
            boolean validIndent = leadingSpaces % 4 == 0 || leadingSpaces % 2 == 0 || !line.startsWith(" ");
            if (validIndent) {
                goodLines++;
            }
        }

        if (checkedLines == 0) return 0.0;
        return roundToOneDecimal((goodLines * 10.0) / checkedLines);
    }

    private double calculateNamingPenalty(String code) {
        if (code == null || code.isBlank()) return 0.0;

        String[] badNames = {" a ", " b ", " x ", " y ", " temp ", " var ", " data "};
        double penalty = 0.0;

        String normalized = " " + code.replaceAll("[\\r\\n\\t]+", " ") + " ";
        for (String bad : badNames) {
            if (normalized.contains(bad)) {
                penalty += 0.5;
            }
        }

        return Math.min(penalty, 3.0);
    }

    private int countLeadingSpaces(String line) {
        int count = 0;
        while (count < line.length() && line.charAt(count) == ' ') {
            count++;
        }
        return count;
    }

    private double clampScore(double value) {
        return Math.max(0, Math.min(10, value));
    }

    private double roundToOneDecimal(double value) {
        return Math.round(value * 10.0) / 10.0;
    }
}
