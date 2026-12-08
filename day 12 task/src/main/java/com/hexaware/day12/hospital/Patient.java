package com.hexaware.day12.hospital;
public class Patient {
    private final String patientId, name;
    public Patient(String patientId, String name) {
        if (patientId == null || patientId.isBlank() || name == null || name.isBlank())
            throw new IllegalArgumentException("Patient details required");
        this.patientId = patientId; this.name = name;
    }
    public String getPatientId() { return patientId; }
    public String getName() { return name; }
}
