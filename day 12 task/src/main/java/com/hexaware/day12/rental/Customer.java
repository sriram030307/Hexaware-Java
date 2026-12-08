package com.hexaware.day12.rental;
public class Customer {
    private final String customerId;
    private final String name;
    public Customer(String customerId, String name) {
        if (customerId == null || customerId.isBlank() || name == null || name.isBlank())
            throw new IllegalArgumentException("Customer details are required");
        this.customerId = customerId; this.name = name;
    }
    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
}
