package org.example.strategy.payment;

public interface PaymentStrategy {
    boolean pay(double amount);
    String getTransactionId();
}
