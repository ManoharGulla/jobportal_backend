package com.jobportal.jobportal.controller;

import com.jobportal.jobportal.model.Recruiter;
import com.jobportal.jobportal.repository.RecruiterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {

    @Autowired
    private RecruiterRepository recruiterRepository;

    // ✅ Recruiter Register API
    @PostMapping("/register")
    public Recruiter registerRecruiter(@RequestBody Recruiter recruiter) {
        return recruiterRepository.save(recruiter);
    }

    // ✅ Recruiter Login API
    @PostMapping("/login")
    public ResponseEntity<?> loginRecruiter(@RequestBody Recruiter recruiter) {
        Optional<Recruiter> existingRecruiter = recruiterRepository.findByEmailAndPassword(
            recruiter.getEmail(), recruiter.getPassword()
        );

        if (existingRecruiter.isPresent()) {
            return ResponseEntity.ok(existingRecruiter.get());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                 .body("Invalid email or password");
        }
    }
}