package com.hexaware.day12.hospital;
public class HospitalDemo {
    public static void main(String[] args) {
        Patient p1 = new Patient("P101", "Kavin");
        Patient p2 = new Patient("P102", "Meera");
        Doctor d1 = new Doctor("D10", "Dr Rao", "Cardiology");
        Doctor d2 = new Doctor("D11", "Dr Iyer", "General Medicine");
        Visit[] visits = {
            new OutPatientVisit("V001", p1, d1, 700, 450),
            new InPatientVisit("V002", p2, d2, 3, 2500, 4000),
            new EmergencyVisit("V003", p1, d2, 1800, 900),
            new OutPatientVisit("V004", p2, d1, 800, 300)
        };
        System.out.println("HOSPITAL BILL SUMMARY");
        double[][] departmentMonthlyTotals = {{1150, 1100}, {11500, 0}};
        for (Visit visit : visits) {
            System.out.printf("%s | %-10s | %-10s | %-18s | ₹%,.2f | after 5%% discount ₹%,.2f%n",
                visit.getVisitId(), visit.getVisitType(), visit.getPatient().getName(),
                visit.getDoctor().getDepartment(), visit.calculateBill(), visit.calculateBill(5));
        }
        String[] departments = {"Cardiology", "General Medicine"};
        for (int i = 0; i < departmentMonthlyTotals.length; i++) {
            double total = 0;
            for (double amount : departmentMonthlyTotals[i]) total += amount;
            System.out.printf("%s monthly total: ₹%.2f%n", departments[i], total);
        }
    }
}
