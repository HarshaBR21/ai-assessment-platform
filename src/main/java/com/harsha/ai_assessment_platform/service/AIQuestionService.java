package com.harsha.ai_assessment_platform.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.harsha.ai_assessment_platform.entity.AIQuestion;
import com.harsha.ai_assessment_platform.repository.AIQuestionRepository;

@Service
public class AIQuestionService {

    @Autowired
    private AIQuestionRepository repository;

    public AIQuestion saveQuestion(AIQuestion question) {
        return repository.save(question);
    }

    public List<AIQuestion> getAllQuestions() {
        return repository.findAll();
    }
}