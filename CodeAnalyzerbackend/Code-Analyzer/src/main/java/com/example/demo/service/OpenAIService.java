package com.example.demo.service;



import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.CodeRequest;
import com.example.demo.dto.OpenAIRequest;
import com.example.demo.dto.OpenAIResponse;

@Service
public class OpenAIService {

    @Value("${openai.api.key}")
    private String apiKey;

    @Value("${openai.api.url}")
    private String apiUrl;

    public String analyzeCode(CodeRequest request) {

        String prompt = """
        Language: %s

        Tasks:
        1. Explain the code line by line
        2. Identify bugs or runtime errors
        3. Suggest improvements
        4. Provide optimized code
        5. Mention time and space complexity

        Code:
        %s
        """.formatted(request.getLanguage(), request.getCode());

        Map<String, String> systemMsg = Map.of(
                "role", "system",
                "content", "You are a senior software engineer and code reviewer."
        );

        Map<String, String> userMsg = Map.of(
                "role", "user",
                "content", prompt
        );

        OpenAIRequest aiRequest = new OpenAIRequest(
                "gpt-4o-mini",
                List.of(systemMsg, userMsg)
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        HttpEntity<OpenAIRequest> entity = new HttpEntity<>(aiRequest, headers);

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<OpenAIResponse> response =
                restTemplate.exchange(apiUrl, HttpMethod.POST, entity, OpenAIResponse.class);

        return response.getBody()
                .getChoices()
                .get(0)
                .getMessage()
                .getContent();
    }
}
