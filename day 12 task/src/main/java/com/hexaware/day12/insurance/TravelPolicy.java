package com.hexaware.day12.insurance;
public class TravelPolicy extends Policy {
    private final int travelDays;
    private final double destinationFactor;
    public TravelPolicy(String no, PolicyStatus status, int travelDays, double destinationFactor) {
        super(no, status);
        if (travelDays < 1 || destinationFactor <= 0) throw new IllegalArgumentException("Invalid travel details");
        this.travelDays = travelDays; this.destinationFactor = destinationFactor;
    }
    @Override public double calculatePremium() { return travelDays * 120.0 * destinationFactor; }
    @Override public String getPolicyType() { return "Travel"; }
}
