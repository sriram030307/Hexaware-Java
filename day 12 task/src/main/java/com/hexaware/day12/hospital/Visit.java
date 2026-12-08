package com.hexaware.day12.hospital;
public abstract class Visit {
    private final String visitId; // immutable identifier
    private final Patient patient; // composition/association through object references
    private final Doctor doctor;
    protected Visit(String visitId, Patient patient, Doctor doctor) {
        if (visitId == null || visitId.isBlank() || patient == null || doctor == null)
            throw new IllegalArgumentException("Visit details required");
        this.visitId = visitId; this.patient = patient; this.doctor = doctor;
    }
    public String getVisitId() { return visitId; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public abstract VisitType getVisitType();
    public abstract double calculateBill();
    public double calculateBill(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) throw new IllegalArgumentException("Discount 0-100");
        return calculateBill() * (1 - discountPercent / 100.0);
    }
}
