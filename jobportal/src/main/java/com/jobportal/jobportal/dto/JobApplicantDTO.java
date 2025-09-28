package com.jobportal.jobportal.dto;

import java.time.LocalDateTime;

public class JobApplicantDTO {
    private Long studentId;
    private String name;
    private String email;
    private String resumeUrl;
    private LocalDateTime appliedAt;

    // ✅ Constructor for custom query mapping
    public JobApplicantDTO(Long studentId, String name, String email, String resumeUrl, LocalDateTime appliedAt) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.resumeUrl = resumeUrl;
        this.appliedAt = appliedAt;
    }

    // ✅ Getters and Setters
    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }

    public LocalDateTime getAppliedAt() {
        return appliedAt;
    }

    public void setAppliedAt(LocalDateTime appliedAt) {
        this.appliedAt = appliedAt;
    }
}