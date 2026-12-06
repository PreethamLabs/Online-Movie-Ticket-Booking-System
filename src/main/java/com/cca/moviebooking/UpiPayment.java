package com.cca.moviebooking;

public class UpiPayment implements PaymentOperations {
    @Override
    public boolean pay(double amount) {
        System.out.printf("Processing UPI payment of Rs. %.2f...%n", amount);
        return true; // Simulated payment for this academic project.
    }

    @Override
    public String getPaymentMethod() { return "UPI"; }
}
