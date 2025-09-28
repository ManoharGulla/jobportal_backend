package com.jobportal.jobportal.controller;

import com.jobportal.jobportal.model.Student;
import com.jobportal.jobportal.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    // ✅ Register API
    @PostMapping("/register")
    public Student registerStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    // ✅ Login API
    @PostMapping("/login")
    public ResponseEntity<?> loginStudent(@RequestBody Student student) {
        Optional<Student> existingStudent = studentRepository.findByEmailAndPassword(
            student.getEmail(), student.getPassword()
        );

        if (existingStudent.isPresent()) {
            return ResponseEntity.ok(existingStudent.get());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                 .body("Invalid email or password");
        }
    }
}