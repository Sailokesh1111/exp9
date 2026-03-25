package com.klu.controller;

import org.springframework.web.bind.annotation.*;

import com.klu.exception.InvalidInputException;
import com.klu.exception.StudentNotFoundException;
import com.klu.model.Student;

@RestController
@RequestMapping("/student")
public class StudentController {

    // Demo API
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {

        // Check invalid input (non-number)
        if (!id.matches("\\d+")) {
            throw new InvalidInputException("Invalid ID format! Please enter a number.");
        }

        int studentId = Integer.parseInt(id);

        // Dummy condition
        if (studentId != 1) {
            throw new StudentNotFoundException("Student with ID " + studentId + " not found!");
        }

        // Valid case
        return new Student(1, "Dheeraj", "CSE");
    }
}