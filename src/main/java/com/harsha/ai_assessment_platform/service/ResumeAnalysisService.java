package com.harsha.ai_assessment_platform.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.harsha.ai_assessment_platform.entity.ResumeAnalysis;
import com.harsha.ai_assessment_platform.repository.ResumeAnalysisRepository;

@Service
public class ResumeAnalysisService {

    @Autowired
    private ResumeAnalysisRepository resumeAnalysisRepository;

    public ResumeAnalysis saveAnalysis(ResumeAnalysis analysis) {
        return resumeAnalysisRepository.save(analysis);
    }

    public List<ResumeAnalysis> getAllAnalysis() {
        return resumeAnalysisRepository.findAll();
    }
}