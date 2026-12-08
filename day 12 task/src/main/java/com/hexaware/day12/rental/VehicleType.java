package com.hexaware.day12.rental;
public enum VehicleType {
    CAR(2500), BIKE(800), VAN(4000);
    private final double dailyRate;
    VehicleType(double dailyRate) { this.dailyRate = dailyRate; }
    public double getDailyRate() { return dailyRate; }
}
