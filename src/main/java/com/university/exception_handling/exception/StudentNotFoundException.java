package com.university.exception_handling.exception;

public class StudentNotFoundException extends RuntimeException {

    private int studentId;

    public StudentNotFoundException(int studentId) {
        super("Student not found with ID: " + studentId);
        this.studentId = studentId;
    }

    public int getStudentId() {
        return studentId;
    }
}