package com.example.demo.controller;




import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.CodeRequest;
import com.example.demo.service.OpenAIService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/analyze")
@CrossOrigin
@Tag(name = "Code Analyzer", description = "Analyze source code using OpenAI")
public class CodeAnalyzerController {

    private final OpenAIService openAIService;

    public CodeAnalyzerController(OpenAIService openAIService) {
        this.openAIService = openAIService;
    }

    @PostMapping
    @Operation(
        summary = "Analyze code",
        description = "Explains code, detects bugs, suggests improvements, and provides optimized version"
    )
    public String analyze(@RequestBody CodeRequest request) {
        return openAIService.analyzeCode(request);
    }
}

