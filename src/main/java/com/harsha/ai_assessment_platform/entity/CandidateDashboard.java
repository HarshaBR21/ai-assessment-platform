package com.harsha.ai_assessment_platform.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "candidate_dashboard")
public class CandidateDashboard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String candidateName;
    private String email;
    private String assessmentName;
    private Integer score;
    private Double percentage;
    private String status;

    public CandidateDashboard() {}

    public CandidateDashboard(Long id, String candidateName, String email,
                              String assessmentName, Integer score,
                              Double percentage, String status) {
        this.id = id;
        this.candidateName = candidateName;
        this.email = email;
        this.assessmentName = assessmentName;
        this.score = score;
        this.percentage = percentage;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCandidateName() { return candidateName; }
    public void setCandidateName(String candidateName) { this.candidateName = candidateName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAssessmentName() { return assessmentName; }
    public void setAssessmentName(String assessmentName) { this.assessmentName = assessmentName; }

    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }

    public Double getPercentage() { return percentage; }
    public void setPercentage(Double percentage) { this.percentage = percentage; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}