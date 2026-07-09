package com.harsha.ai_assessment_platform.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.harsha.ai_assessment_platform.ai.GeminiService;

@RestController
@RequestMapping("/ai")
public class AIController {

    @Autowired
    private GeminiService geminiService;

    @PostMapping("/analyze")
    public String analyzeResume(@RequestBody String resumeText) {

        return geminiService.analyzeResume(resumeText);

    }
}