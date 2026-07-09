package com.harsha.ai_assessment_platform.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.harsha.ai_assessment_platform.entity.CandidateAnswer;
import com.harsha.ai_assessment_platform.service.CandidateAnswerService;

@RestController
@RequestMapping("/candidate-answers")
public class CandidateAnswerController {

    @Autowired
    private CandidateAnswerService candidateAnswerService;

    @PostMapping
    public CandidateAnswer submitAnswer(@RequestBody CandidateAnswer candidateAnswer) {
        return candidateAnswerService.submitAnswer(candidateAnswer);
    }

    @GetMapping
    public List<CandidateAnswer> getAllAnswers() {
        return candidateAnswerService.getAllAnswers();
    }
}