package com.cca.moviebooking;

public class CardPayment implements PaymentOperations {
    @Override
    public boolean pay(double amount) {
        System.out.printf("Processing card payment of Rs. %.2f...%n", amount);
        return true; // Simulated payment for this academic project.
    }

    @Override
    public String getPaymentMethod() { return "Card"; }
}
