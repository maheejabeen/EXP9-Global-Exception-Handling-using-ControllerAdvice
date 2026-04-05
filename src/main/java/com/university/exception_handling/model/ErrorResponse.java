package com.university.exception_handling.model;

import java.time.LocalDateTime;

public class ErrorResponse {

    private LocalDateTime timestamp;
    private String message;
    private int statusCode;
    private String error;

    public ErrorResponse(String message, int statusCode, String error) {
        this.timestamp = LocalDateTime.now();
        this.message = message;
        this.statusCode = statusCode;
        this.error = error;
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public String getMessage() { return message; }
    public int getStatusCode() { return statusCode; }
    public String getError() { return error; }
}