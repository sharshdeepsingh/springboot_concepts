package com.sharshdeep.dto.response;

import java.time.LocalDateTime;
import java.util.Map;

public class ValidationExceptionResponseDTO {

    private String message;
    private String error;
    private int statusCode;
    private LocalDateTime timestamp;
    private String path;
    private Map<String,String> fieldErrors;

    public ValidationExceptionResponseDTO(String message, String error, int statusCode, LocalDateTime timestamp, String path, Map<String, String> fieldErrors) {
        this.message = message;
        this.error = error;
        this.statusCode = statusCode;
        this.timestamp = timestamp;
        this.path = path;
        this.fieldErrors = fieldErrors;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public Map<String, String> getFieldErrors() {
        return fieldErrors;
    }

    public void setFieldErrors(Map<String, String> fieldErrors) {
        this.fieldErrors = fieldErrors;
    }
}
