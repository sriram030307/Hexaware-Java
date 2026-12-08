package com.hexaware.day12.hospital;
public class InPatientVisit extends Visit {
    private final int days;
    private final double perDayCharge, treatmentCharge;
    public InPatientVisit(String id, Patient p, Doctor d, int days, double perDayCharge, double treatmentCharge) {
        super(id, p, d);
        if (days < 1 || perDayCharge < 0 || treatmentCharge < 0) throw new IllegalArgumentException("Invalid inpatient charges");
        this.days = days; this.perDayCharge = perDayCharge; this.treatmentCharge = treatmentCharge;
    }
    @Override public VisitType getVisitType() { return VisitType.INPATIENT; }
    @Override public double calculateBill() { return days * perDayCharge + treatmentCharge; }
}
