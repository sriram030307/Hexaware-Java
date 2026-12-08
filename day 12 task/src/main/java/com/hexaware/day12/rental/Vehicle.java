package com.hexaware.day12.rental;
public abstract class Vehicle {
    private final String registrationNumber;
    private final VehicleType type;
    protected Vehicle(String registrationNumber, VehicleType type) {
        if (registrationNumber == null || !registrationNumber.matches("[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}"))
            throw new IllegalArgumentException("Registration must look like TN01AB1234");
        this.registrationNumber = registrationNumber;
        this.type = type;
    }
    public String getRegistrationNumber() { return registrationNumber; }
    public VehicleType getType() { return type; }
    public double dailyRate() { return type.getDailyRate(); }
    public abstract double lateFee(int days);
}
