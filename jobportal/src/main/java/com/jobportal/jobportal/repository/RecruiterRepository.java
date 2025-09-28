package com.jobportal.jobportal.repository;

import com.jobportal.jobportal.model.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {
    Optional<Recruiter> findByEmailAndPassword(String email, String password);
}