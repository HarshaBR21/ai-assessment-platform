package com.harsha.ai_assessment_platform.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.harsha.ai_assessment_platform.entity.HRDashboard;
import com.harsha.ai_assessment_platform.repository.HRDashboardRepository;

@Service
public class HRDashboardService {

    @Autowired
    private HRDashboardRepository repository;

    public HRDashboard save(HRDashboard dashboard) {
        return repository.save(dashboard);
    }

    public List<HRDashboard> getAll() {
        return repository.findAll();
    }
}