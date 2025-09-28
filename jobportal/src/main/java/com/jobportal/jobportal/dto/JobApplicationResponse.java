package com.jobportal.jobportal.dto;

public class JobApplicationResponse {

    private Long jobApplicationId;
    private Long jobPostId;
    private String jobTitle;
    private String companyName;
    private String location;
    private String appliedAt;

    // Constructor
    public JobApplicationResponse(Long jobApplicationId, Long jobPostId, String jobTitle, String companyName, String location, String appliedAt) {
        this.jobApplicationId = jobApplicationId;
        this.jobPostId = jobPostId;
        this.jobTitle = jobTitle;
        this.companyName = companyName;
        this.location = location;
        this.appliedAt = appliedAt;
    }

    // Getters and Setters
    public Long getJobApplicationId() {
        return jobApplicationId;
    }

    public void setJobApplicationId(Long jobApplicationId) {
        this.jobApplicationId = jobApplicationId;
    }

    public Long getJobPostId() {
        return jobPostId;
    }

    public void setJobPostId(Long jobPostId) {
        this.jobPostId = jobPostId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getAppliedAt() {
        return appliedAt;
    }

    public void setAppliedAt(String appliedAt) {
        this.appliedAt = appliedAt;
    }
}