package com.example.appointmentservice.dto;

import java.time.LocalDateTime;

public class RateLimitErrorResponse {
    private String data;
    private String message;
    private int status;
    private String timestamp;

    // Constructor mặc định
    public RateLimitErrorResponse() {
    }

    // Constructor với tham số
    public RateLimitErrorResponse(String data, String message, int status) {
        this.data = data;
        this.message = message;
        this.status = status;
        this.timestamp = LocalDateTime.now().toString();
    }

    // Getters và Setters
    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}