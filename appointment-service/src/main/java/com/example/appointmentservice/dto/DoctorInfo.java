package com.example.appointmentservice.dto;

public class DoctorInfo {
    private String id;
    private String name;
    private String specialty;
    private String department;
    private boolean available;

    // Constructor mặc định
    public DoctorInfo() {
    }

    public DoctorInfo(String id, String name, String specialty, String department, boolean available) {
        this.id = id;
        this.name = name;
        this.specialty = specialty;
        this.department = department;
        this.available = available;
    }

    // Getters và Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}