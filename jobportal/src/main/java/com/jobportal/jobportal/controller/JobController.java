package com.jobportal.jobportal.controller;

import com.jobportal.jobportal.model.Job;
import com.jobportal.jobportal.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:3000") // allows frontend to call backend
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    // ✅ Post a new job
    @PostMapping("/post")
    public Job postJob(@RequestBody Job job) {
        return jobRepository.save(job);
    }

    // ✅ Get all posted jobs (changed URL to match frontend)
    @GetMapping
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }
}