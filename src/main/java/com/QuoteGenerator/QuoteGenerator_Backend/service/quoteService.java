package com.QuoteGenerator.QuoteGenerator_Backend.service;

import com.QuoteGenerator.QuoteGenerator_Backend.dto.QuoteResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class quoteService {

    @Value("${groq.api.key}")
    private String apiKey;

    @Value("${groq.api.url}")
    private String apiUrl;

    @Value("${groq.model}")
    private String apiModel;

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public quoteService(RestTemplate restTemplate, ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }

    public QuoteResponse getQuote(String category) {
        try {
            // Build headers
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + apiKey);
            headers.set("Content-Type", "application/json");

            // Build prompt
            String prompt = String.format(
                    "Generate a single quote about \"%s\". " +
                            "Respond ONLY in this exact JSON format with no extra text or markdown: " +
                            "{\"text\": \"...\", \"author\": \"...\", \"category\": \"%s\"}",
                    category, category
            );

            // Groq request body (OpenAI compatible format)
            Map<String, Object> requestBody = Map.of(
                    "model", apiModel,
                    "messages", List.of(
                            Map.of("role", "user", "content", prompt)
                    )
            );

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            // Call Groq API
            ResponseEntity<String> response = restTemplate.exchange(
                    apiUrl,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

            // Parse Groq response
            JsonNode root = objectMapper.readTree(response.getBody());
            String content = root
                    .at("/choices/0/message/content")
                    .asText();

            // Clean markdown backticks if present
            content = content.replaceAll("```json", "").replaceAll("```", "").trim();

            // Parse into QuoteResponse
            return objectMapper.readValue(content, QuoteResponse.class);

        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch quote: " + e.getMessage(), e);
        }
    }
}