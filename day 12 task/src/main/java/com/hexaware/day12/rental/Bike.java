package com.hexaware.day12.rental;
public class Bike extends Vehicle implements Insurable {
    public Bike(String reg) { super(reg, VehicleType.BIKE); }
    @Override public double lateFee(int days) { return Math.max(0, days) * 150.0; }
    @Override public double calculateInsurance() { return 300.0; }
}
