package com.harsha.ai_assessment_platform.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "hr_dashboard")
public class HRDashboard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String candidateName;
    private String resumeScore;
    private String assessmentScore;
    private String recommendation;
    private String status;

    public HRDashboard() {}

    public HRDashboard(Long id, String candidateName, String resumeScore,
            String assessmentScore, String recommendation, String status) {
        this.id = id;
        this.candidateName = candidateName;
        this.resumeScore = resumeScore;
        this.assessmentScore = assessmentScore;
        this.recommendation = recommendation;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCandidateName() { return candidateName; }
    public void setCandidateName(String candidateName) { this.candidateName = candidateName; }

    public String getResumeScore() { return resumeScore; }
    public void setResumeScore(String resumeScore) { this.resumeScore = resumeScore; }

    public String getAssessmentScore() { return assessmentScore; }
    public void setAssessmentScore(String assessmentScore) { this.assessmentScore = assessmentScore; }

    public String getRecommendation() { return recommendation; }
    public void setRecommendation(String recommendation) { this.recommendation = recommendation; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}