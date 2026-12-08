package com.hexaware.day12.rental;
public class Van extends Vehicle {
    public Van(String reg) { super(reg, VehicleType.VAN); }
    @Override public double lateFee(int days) { return Math.max(0, days) * 750.0; }
}
