package com.hexaware.day12.insurance;
public class HomePolicy extends Policy {
    private final double propertyValue;
    public HomePolicy(String no, PolicyStatus status, double propertyValue) {
        super(no, status);
        if (propertyValue <= 0) throw new IllegalArgumentException("Property value must be positive");
        this.propertyValue = propertyValue;
    }
    @Override public double calculatePremium() { return propertyValue * 0.004; }
    @Override public String getPolicyType() { return "Home"; }
}
