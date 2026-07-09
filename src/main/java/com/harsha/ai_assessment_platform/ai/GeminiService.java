package com.harsha.ai_assessment_platform.ai;

import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    public String analyzeResume(String resumeText) {

        return """
        Skills:
        Java
        Spring Boot
        Hibernate
        SQL
        AWS

        Recommendation:
        Good Candidate

        Generate 20 Java Questions
        """;
    }
}