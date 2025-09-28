package com.jobportal.jobportal.repository;

import com.jobportal.jobportal.model.Job;
import com.jobportal.jobportal.model.JobApplication;
import com.jobportal.jobportal.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    List<JobApplication> findByStudent(Student student);
    List<JobApplication> findByJob(Job job);
    Optional<JobApplication> findByStudentAndJob(Student student, Job job);
    void deleteByStudentAndJob(Student student, Job job);
}