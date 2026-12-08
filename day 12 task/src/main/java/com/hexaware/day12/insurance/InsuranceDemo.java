package com.hexaware.day12.insurance;
public class InsuranceDemo {
    public static void main(String[] args) {
        Policy[] policies = {
            new MotorPolicy("POL-1001", PolicyStatus.ACTIVE, 600000, 1),
            new HealthPolicy("POL-1002", PolicyStatus.ACTIVE, 32, 500000),
            new TravelPolicy("POL-1003", PolicyStatus.DRAFT, 7, 1.4),
            new MotorPolicy("POL-1004", PolicyStatus.LAPSED, 850000, 0),
            new HealthPolicy("POL-1005", PolicyStatus.ACTIVE, 54, 800000),
            new TravelPolicy("POL-1006", PolicyStatus.ACTIVE, 12, 1.8),
            new MotorPolicy("POL-1007", PolicyStatus.CANCELLED, 450000, 2),
            new HealthPolicy("POL-1008", PolicyStatus.ACTIVE, 25, 300000),
            new HomePolicy("POL-1009", PolicyStatus.ACTIVE, 7500000)
        };
        System.out.println("POLICY PREMIUM REPORT");
        for (Policy p : policies)
            System.out.printf("%-10s %-10s %-10s ₹%,.2f%n",
                p.getPolicyNumber(), p.getPolicyType(), p.getStatus(), p.calculatePremium());

        double[][] monthlyByRegion = {{12000, 13500, 11000}, {9800, 10500, 11200}};
        String[] regions = {"North", "South"};
        for (int r = 0; r < monthlyByRegion.length; r++) {
            double total = 0;
            for (double amount : monthlyByRegion[r]) total += amount;
            System.out.printf("%s region total: ₹%.2f%n", regions[r], total);
        }

        double[][] jaggedBranches = {{1200, 1500}, {900, 1100, 1300}, {1800}};
        for (int r = 0; r < jaggedBranches.length; r++) {
            double total = 0;
            for (double amount : jaggedBranches[r]) total += amount;
            System.out.printf("Region %d (%d branches): ₹%.2f%n", r + 1, jaggedBranches[r].length, total);
        }
    }
}
