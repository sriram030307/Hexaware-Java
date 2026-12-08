package com.hexaware.day12.insurance;
public class HealthPolicy extends Policy {
    private final int age;
    private final double cover;
    public HealthPolicy(String no, PolicyStatus status, int age, double cover) {
        super(no, status);
        if (age < 1 || age > 120 || cover <= 0) throw new IllegalArgumentException("Invalid health details");
        this.age = age; this.cover = cover;
    }
    @Override public double calculatePremium() {
        return cover * 0.012 + age * 90.0;
    }
    @Override public String getPolicyType() { return "Health"; }
}
