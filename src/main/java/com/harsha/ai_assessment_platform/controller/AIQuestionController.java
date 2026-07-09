package com.harsha.ai_assessment_platform.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.harsha.ai_assessment_platform.entity.AIQuestion;
import com.harsha.ai_assessment_platform.service.AIQuestionService;

@RestController
@RequestMapping("/ai-questions")
public class AIQuestionController {

    @Autowired
    private AIQuestionService service;

    @PostMapping
    public AIQuestion saveQuestion(@RequestBody AIQuestion question) {
        return service.saveQuestion(question);
    }

    @GetMapping
    public List<AIQuestion> getAllQuestions() {
        return service.getAllQuestions();
    }
}