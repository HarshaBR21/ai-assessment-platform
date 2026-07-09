package com.harsha.ai_assessment_platform.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.harsha.ai_assessment_platform.entity.CandidateDashboard;
import com.harsha.ai_assessment_platform.service.CandidateDashboardService;

@RestController
@RequestMapping("/candidate-dashboard")
public class CandidateDashboardController {

    @Autowired
    private CandidateDashboardService service;

    @PostMapping
    public CandidateDashboard save(@RequestBody CandidateDashboard dashboard) {
        return service.save(dashboard);
    }

    @GetMapping
    public List<CandidateDashboard> getAll() {
        return service.getAll();
    }
}