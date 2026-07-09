package com.harsha.ai_assessment_platform.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.harsha.ai_assessment_platform.entity.HRDashboard;
import com.harsha.ai_assessment_platform.service.HRDashboardService;

@RestController
@RequestMapping("/hr-dashboard")
public class HRDashboardController {

    @Autowired
    private HRDashboardService service;

    @PostMapping
    public HRDashboard save(@RequestBody HRDashboard dashboard) {
        return service.save(dashboard);
    }

    @GetMapping
    public List<HRDashboard> getAll() {
        return service.getAll();
    }
}