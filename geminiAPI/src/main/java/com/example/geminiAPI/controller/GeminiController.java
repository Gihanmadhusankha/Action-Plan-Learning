package com.example.geminiAPI.controller;

import com.example.geminiAPI.service.GeminiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1")
public class GeminiController {
    private final GeminiService geminiService;

    public GeminiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @GetMapping("/askGemini")
    public String askGemini(@RequestBody String prompt) {
        return geminiService.askGemini(prompt);
    }
}