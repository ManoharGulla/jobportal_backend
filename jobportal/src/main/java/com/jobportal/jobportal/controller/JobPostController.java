package com.jobportal.jobportal.controller;

import com.jobportal.jobportal.model.JobPost;
import com.jobportal.jobportal.repository.JobPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/jobposts")
public class JobPostController {

    @Autowired
    private JobPostRepository jobPostRepository;

    // 1. Create a new job post
    @PostMapping
    public JobPost createJobPost(@RequestBody JobPost jobPost) {
        return jobPostRepository.save(jobPost);
    }

    // 2. Get all job posts
    @GetMapping
    public List<JobPost> getAllJobPosts() {
        return jobPostRepository.findAll();
    }

    // 3. Get job post by ID
    @GetMapping("/{id}")
    public ResponseEntity<JobPost> getJobPostById(@PathVariable Long id) {
        Optional<JobPost> jobPost = jobPostRepository.findById(id);
        return jobPost.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.notFound().build());
    }
}