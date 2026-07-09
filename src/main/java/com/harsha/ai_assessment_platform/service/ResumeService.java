package com.harsha.ai_assessment_platform.service;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.harsha.ai_assessment_platform.entity.Resume;
import com.harsha.ai_assessment_platform.repository.ResumeRepository;

@Service
public class ResumeService {

    @Autowired
    private ResumeRepository resumeRepository;

    private final String uploadDir = "uploads/";

    public Resume uploadResume(Long userId, MultipartFile file) throws IOException {

        File folder = new File(uploadDir);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        String fileName = file.getOriginalFilename();

        File destination = new File(uploadDir + fileName);

        file.transferTo(destination);

        Resume resume = new Resume();

        resume.setUserId(userId);
        resume.setFileName(fileName);
        resume.setFilePath(destination.getAbsolutePath());

        return resumeRepository.save(resume);
    }

    public List<Resume> getAllResumes() {
        return resumeRepository.findAll();
    }
}