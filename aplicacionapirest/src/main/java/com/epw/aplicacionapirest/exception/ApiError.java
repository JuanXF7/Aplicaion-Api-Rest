package com.epw.aplicacionapirest.exception;

import java.time.Instant;
import java.util.List;

public class ApiError {

    private String code;
    private String message;
    private Instant timestamp;
    private String path;
    private List<String> errors; 

    public ApiError(String code, String message, Instant timestamp, String path) {
        this.code = code;
        this.message = message;
        this.timestamp = timestamp;
        this.path = path;
    }

    public ApiError(String code, String message, Instant timestamp, String path, List<String> errors) {
        this.code = code;
        this.message = message;
        this.timestamp = timestamp;
        this.path = path;
        this.errors = errors;
    }

    public String getCode() { return code; }
    public String getMessage() { return message; }
    public Instant getTimestamp() { return timestamp; }
    public String getPath() { return path; }
    public List<String> getErrors() { return errors; }
}