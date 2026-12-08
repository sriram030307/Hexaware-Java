package com.hexaware.day12.hospital;
public class EmergencyVisit extends Visit {
    private final double baseCharge, surcharge;
    public EmergencyVisit(String id, Patient p, Doctor d, double baseCharge, double surcharge) {
        super(id, p, d);
        if (baseCharge < 0 || surcharge < 0) throw new IllegalArgumentException("Charges cannot be negative");
        this.baseCharge = baseCharge; this.surcharge = surcharge;
    }
    @Override public VisitType getVisitType() { return VisitType.EMERGENCY; }
    @Override public double calculateBill() { return baseCharge + surcharge; }
}
