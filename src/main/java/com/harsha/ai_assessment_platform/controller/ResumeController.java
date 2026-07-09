package com.harsha.ai_assessment_platform.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.harsha.ai_assessment_platform.entity.Resume;
import com.harsha.ai_assessment_platform.service.ResumeService;

@RestController
@RequestMapping("/resumes")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @PostMapping("/upload")
    public Resume uploadResume(
            @RequestParam Long userId,
            @RequestParam MultipartFile file) throws IOException {

        return resumeService.uploadResume(userId, file);
    }

    @GetMapping
    public List<Resume> getAllResumes() {
        return resumeService.getAllResumes();
    }
}