package com.jobportal.jobportal.repository;

import com.jobportal.jobportal.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository  // This tells Spring to create a bean for this interface
public interface JobPostRepository extends JpaRepository<JobPost, Long> {
    // No need to write any code – Spring Data JPA gives you all basic CRUD operations
}