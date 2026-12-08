package com.hexaware.day12.rental;
public class Rental {
    private final Vehicle vehicle;       // HAS-A Vehicle
    private final Customer customer;     // HAS-A Customer
    private final int days;
    private final int lateDays;
    public Rental(Vehicle vehicle, Customer customer, int days, int lateDays) {
        if (vehicle == null || customer == null || days < 1 || lateDays < 0)
            throw new IllegalArgumentException("Invalid rental details");
        this.vehicle = vehicle; this.customer = customer; this.days = days; this.lateDays = lateDays;
    }
    public double calculateAmount() {
        return vehicle.dailyRate() * days + vehicle.lateFee(lateDays);
    }
    public void printInvoice() {
        System.out.printf("Customer: %s (%s)%nVehicle: %s - %s%nDays: %d%nTotal: ₹%.2f%n",
            customer.getName(), customer.getCustomerId(), vehicle.getType(),
            vehicle.getRegistrationNumber(), days, calculateAmount());
    }
}
