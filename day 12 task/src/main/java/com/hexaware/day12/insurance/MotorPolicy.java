package com.hexaware.day12.insurance;
public class MotorPolicy extends Policy {
    private final double insuredValue;
    private final int claimCount;
    public MotorPolicy(String no, PolicyStatus status, double insuredValue, int claimCount) {
        super(no, status);
        if (insuredValue <= 0 || claimCount < 0) throw new IllegalArgumentException("Invalid motor details");
        this.insuredValue = insuredValue; this.claimCount = claimCount;
    }
    @Override public double calculatePremium() {
        return insuredValue * 0.025 + claimCount * 750.0;
    }
    @Override public String getPolicyType() { return "Motor"; }
}
