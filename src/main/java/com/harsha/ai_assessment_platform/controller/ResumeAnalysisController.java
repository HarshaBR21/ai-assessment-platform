package com.harsha.ai_assessment_platform.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.harsha.ai_assessment_platform.entity.ResumeAnalysis;
import com.harsha.ai_assessment_platform.service.ResumeAnalysisService;

@RestController
@RequestMapping("/resume-analysis")
public class ResumeAnalysisController {

    @Autowired
    private ResumeAnalysisService resumeAnalysisService;

    @PostMapping
    public ResumeAnalysis saveAnalysis(@RequestBody ResumeAnalysis analysis) {
        return resumeAnalysisService.saveAnalysis(analysis);
    }

    @GetMapping
    public List<ResumeAnalysis> getAllAnalysis() {
        return resumeAnalysisService.getAllAnalysis();
    }
}