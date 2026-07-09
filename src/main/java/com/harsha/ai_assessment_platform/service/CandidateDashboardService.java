package com.harsha.ai_assessment_platform.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.harsha.ai_assessment_platform.entity.CandidateDashboard;
import com.harsha.ai_assessment_platform.repository.CandidateDashboardRepository;

@Service
public class CandidateDashboardService {

    @Autowired
    private CandidateDashboardRepository repository;

    public CandidateDashboard save(CandidateDashboard dashboard) {
        return repository.save(dashboard);
    }

    public List<CandidateDashboard> getAll() {
        return repository.findAll();
    }
}