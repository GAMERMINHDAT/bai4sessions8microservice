package com.example.appointmentservice.dto;

import java.util.List;

public class DoctorSearchResponse {
    private List<DoctorInfo> doctors;
    private int totalCount;
    private String message;

    // Constructor mặc định
    public DoctorSearchResponse() {
    }

    public DoctorSearchResponse(List<DoctorInfo> doctors, int totalCount, String message) {
        this.doctors = doctors;
        this.totalCount = totalCount;
        this.message = message;
    }

    // Getters và Setters
    public List<DoctorInfo> getDoctors() {
        return doctors;
    }

    public void setDoctors(List<DoctorInfo> doctors) {
        this.doctors = doctors;
    }

    public int getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}