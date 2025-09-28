package com.jobportal.jobportal.controller;

import com.jobportal.jobportal.model.Job;
import com.jobportal.jobportal.model.JobApplication;
import com.jobportal.jobportal.model.Student;
import com.jobportal.jobportal.repository.JobApplicationRepository;
import com.jobportal.jobportal.repository.JobRepository;
import com.jobportal.jobportal.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/applications")  // ✅ Changed to match your frontend/Postman URL
public class JobApplicationController {

    @Autowired
    private JobApplicationRepository jobApplicationRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private JobRepository jobRepository;

    // ✅ Apply for a Job (expects JSON)
    @PostMapping("/apply")
    public ResponseEntity<?> applyForJob(@RequestBody Map<String, Long> payload) {
        Long studentId = payload.get("studentId");
        Long jobId = payload.get("jobId");

        Student student = studentRepository.findById(studentId).orElse(null);
        Job job = jobRepository.findById(jobId).orElse(null);

        Map<String, String> response = new HashMap<>();

        if (student == null || job == null) {
            response.put("error", "Student or Job not found");
            return ResponseEntity.badRequest().body(response);
        }

        JobApplication jobApplication = new JobApplication(student, job);
        jobApplicationRepository.save(jobApplication);

        response.put("message", "Job application submitted successfully");
        return ResponseEntity.ok(response);
    }

    // ✅ Get All Applications by Student ID
    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getApplicationsByStudent(@PathVariable Long studentId) {
        Student student = studentRepository.findById(studentId).orElse(null);

        if (student == null) {
            Map<String, String> response = new HashMap<>();
            response.put("error", "Student not found");
            return ResponseEntity.status(404).body(response);
        }

        List<JobApplication> applications = jobApplicationRepository.findByStudent(student);
        return ResponseEntity.ok(applications);
    }

    // ✅ Get All Applicants for a Job Post
    @GetMapping("/job/{jobId}")
    public ResponseEntity<?> getApplicantsByJob(@PathVariable Long jobId) {
        Job job = jobRepository.findById(jobId).orElse(null);

        if (job == null) {
            Map<String, String> response = new HashMap<>();
            response.put("error", "Job post not found");
            return ResponseEntity.status(404).body(response);
        }

        List<JobApplication> applications = jobApplicationRepository.findByJob(job);
        return ResponseEntity.ok(applications);
    }

    // ✅ Delete a Job Application
    @DeleteMapping("/{applicationId}")
    public ResponseEntity<?> deleteApplication(@PathVariable Long applicationId) {
        Map<String, String> response = new HashMap<>();
        if (jobApplicationRepository.existsById(applicationId)) {
            jobApplicationRepository.deleteById(applicationId);
            response.put("message", "Job application deleted successfully");
            return ResponseEntity.ok(response);
        } else {
            response.put("error", "Application not found");
            return ResponseEntity.status(404).body(response);
        }
    }
}