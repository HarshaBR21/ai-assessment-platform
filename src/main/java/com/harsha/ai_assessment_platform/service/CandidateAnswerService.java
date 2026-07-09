package com.harsha.ai_assessment_platform.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.harsha.ai_assessment_platform.entity.CandidateAnswer;
import com.harsha.ai_assessment_platform.repository.CandidateAnswerRepository;

@Service
public class CandidateAnswerService {

    @Autowired
    private CandidateAnswerRepository candidateAnswerRepository;

    public CandidateAnswer submitAnswer(CandidateAnswer candidateAnswer) {
        return candidateAnswerRepository.save(candidateAnswer);
    }

    public List<CandidateAnswer> getAllAnswers() {
        return candidateAnswerRepository.findAll();
    }
}