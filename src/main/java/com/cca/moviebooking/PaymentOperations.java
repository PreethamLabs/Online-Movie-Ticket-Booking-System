package com.cca.moviebooking;

public interface PaymentOperations {
    boolean pay(double amount);
    String getPaymentMethod();
}
