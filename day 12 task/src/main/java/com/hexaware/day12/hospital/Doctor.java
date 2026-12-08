package com.hexaware.day12.hospital;
public class Doctor {
    private final String doctorId, name, department;
    public Doctor(String doctorId, String name, String department) {
        if (doctorId == null || doctorId.isBlank() || name == null || name.isBlank() ||
            department == null || department.isBlank()) throw new IllegalArgumentException("Doctor details required");
        this.doctorId = doctorId; this.name = name; this.department = department;
    }
    public String getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
}
