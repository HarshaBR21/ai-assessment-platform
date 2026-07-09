package com.harsha.ai_assessment_platform.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.harsha.ai_assessment_platform.entity.Result;
import com.harsha.ai_assessment_platform.service.ResultService;

@RestController
@RequestMapping("/results")
public class ResultController {

    @Autowired
    private ResultService resultService;

    @PostMapping("/calculate")
    public Result calculateResult(@RequestParam Long userId,
                                  @RequestParam Long assessmentId) {

        return resultService.calculateResult(userId, assessmentId);
    }

    @GetMapping
    public List<Result> getAllResults() {
        return resultService.getAllResults();
    }
}