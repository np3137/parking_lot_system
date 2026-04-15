package org.example.strategy.payment.impl;

import org.example.strategy.payment.PaymentStrategy;

import java.util.UUID;

public class UPIPayment implements PaymentStrategy {
    private final String upiId;
    private String transactionId;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public boolean pay(double amount) {
        this.transactionId = "UPI-" + UUID.randomUUID().toString().substring(0, 8);
        System.out.printf("  📱 UPI %s paid $%.2f (Txn: %s)%n", upiId, amount, transactionId);
        return true;
    }

    @Override
    public String getTransactionId() {
        return transactionId;
    }
}