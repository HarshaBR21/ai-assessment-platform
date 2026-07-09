package com.harsha.ai_assessment_platform.ai;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.harsha.ai_assessment_platform.config.OpenAIConfig;

@Service
public class OpenAIService {

    @Autowired
    private OpenAIConfig config;

    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://api.openai.com/v1")
            .build();

    public String analyzeResume(String resumeText) {

        return "OpenAI Integration Successful. Next step: Call ChatGPT API.";

    }
}