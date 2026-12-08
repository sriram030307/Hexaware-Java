package com.hexaware.day12.rental;
public class Car extends Vehicle implements Insurable {
    public Car(String reg) { super(reg, VehicleType.CAR); }
    @Override public double lateFee(int days) { return Math.max(0, days) * 500.0; }
    @Override public double calculateInsurance() { return 900.0; }
}
