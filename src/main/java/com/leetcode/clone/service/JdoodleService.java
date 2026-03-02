package com.leetcode.clone.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class JdoodleService {

    @Value("${jdoodle.client-id}")
    private String clientId;

    @Value("${jdoodle.client-secret}")
    private String clientSecret;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ExecutionResult executeCode(String language, String sourceCode, String stdin) {
        try {
            log.info("Executing {} code (length={})", language, sourceCode.length());

            // ✅ JSON BODY - Matches your working manual test EXACTLY
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("clientId", clientId);
            requestBody.put("clientSecret", clientSecret);
            requestBody.put("language", "java");
            requestBody.put("versionIndex", "4");
            requestBody.put("script", sourceCode);  // ✅ CRITICAL: "script"
            requestBody.put("stdin", stdin);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);  // ✅ JSON!
            headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);

            log.info("✅ Sending JSON to https://api.jdoodle.com/v1/execute");
            ResponseEntity<String> response = restTemplate.postForEntity(
                    "https://api.jdoodle.com/v1/execute",
                    request,
                    String.class
            );

            log.info("✅ Response: {} {}", response.getStatusCode(), response.getBody());

            if (response.getStatusCode() == HttpStatus.OK) {
                JsonNode json = objectMapper.readTree(response.getBody());
                return new ExecutionResult(
                        json.path("output").asText("No output"),
                        json.path("cpuTime").asDouble(0.0),
                        json.path("memory").asLong(0L),
                        "SUCCESS"
                );
            }
            return new ExecutionResult("HTTP " + response.getStatusCode(), 0.0, 0L, "HTTP_ERROR");

        } catch (Exception e) {
            log.error("JDooodle failed", e);
            return new ExecutionResult("ERROR: " + e.getMessage(), 0.0, 0L, "ERROR");
        }
    }
}
