package com.hexaware.day12.hospital;
public class OutPatientVisit extends Visit {
    private final double consultationFee, testCharges;
    public OutPatientVisit(String id, Patient p, Doctor d, double consultationFee, double testCharges) {
        super(id, p, d);
        if (consultationFee < 0 || testCharges < 0) throw new IllegalArgumentException("Charges cannot be negative");
        this.consultationFee = consultationFee; this.testCharges = testCharges;
    }
    @Override public VisitType getVisitType() { return VisitType.OUTPATIENT; }
    @Override public double calculateBill() { return consultationFee + testCharges; }
}
