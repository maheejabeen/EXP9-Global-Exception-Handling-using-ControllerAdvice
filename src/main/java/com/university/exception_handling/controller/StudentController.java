package com.university.exception_handling.controller;

import com.university.exception_handling.exception.InvalidInputException;
import com.university.exception_handling.exception.StudentNotFoundException;
import com.university.exception_handling.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
public class StudentController {

    // Sample student data
    private List<Student> students = Arrays.asList(
            new Student(1, "Alice",   "Computer Science", 2),
            new Student(2, "Bob",     "Data Science",     3),
            new Student(3, "Charlie", "Cybersecurity",    1),
            new Student(4, "Diana",   "AI & ML",          2)
    );

    // GET all students
    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return students;
    }

    // GET student by ID - throws StudentNotFoundException if not found
    @GetMapping("/student/{id}")
    public Student getStudentById(@PathVariable int id) {
        // Validate input
        if (id <= 0) {
            throw new InvalidInputException("Student ID must be a positive number! Got: " + id);
        }

        for (Student s : students) {
            if (s.getId() == id) return s;
        }

        // Throw custom exception if not found
        throw new StudentNotFoundException(id);
    }

    // GET student by name - throws InvalidInputException if name is blank
    @GetMapping("/student/search")
    public Student getStudentByName(@RequestParam String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Student name cannot be blank!");
        }

        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) return s;
        }

        throw new InvalidInputException("No student found with name: " + name);
    }
}