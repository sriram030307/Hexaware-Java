package com.hexaware.day12.insurance;

public abstract class Policy {
    private final String policyNumber;
    private PolicyStatus status;

    protected Policy(String policyNumber, PolicyStatus status) {
        if (policyNumber == null || !policyNumber.matches("POL-[0-9]{4}"))
            throw new IllegalArgumentException("Policy number must match POL-1234");
        this.policyNumber = policyNumber;
        this.status = status;
    }
    public String getPolicyNumber() { return policyNumber; }
    public PolicyStatus getStatus() { return status; }
    public void setStatus(PolicyStatus status) {
        if (status == null) throw new IllegalArgumentException("Status is required");
        this.status = status;
    }
    public abstract double calculatePremium();
    public abstract String getPolicyType();
}
