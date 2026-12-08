package com.hexaware.day12.rental;
public class RentalDemo {
    public static void main(String[] args) {
        Customer customer = new Customer("C101", "Ananya");
        Rental[] rentals = {
            new Rental(new Car("TN01AB1234"), customer, 3, 1),
            new Rental(new Bike("TN09CD5678"), customer, 2, 2),
            new Rental(new Van("TN10EF9012"), customer, 4, 0)
        };
        for (Rental rental : rentals) {
            rental.printInvoice();
            System.out.println("------------------------------");
        }
        Vehicle insured = new Car("TN11GH3456");
        if (insured instanceof Insurable item)
            System.out.printf("Insurance: ₹%.2f%n", item.calculateInsurance());
    }
}
