package org.example.strategy.payment.impl;

import org.example.strategy.payment.PaymentStrategy;

import java.util.UUID;

public class CashPayment implements PaymentStrategy {
    private String transactionId;

    @Override
    public boolean pay(double amount) {
        this.transactionId = "CASH-" + UUID.randomUUID().toString().substring(0, 8);
        System.out.printf("  💵 Cash paid $%.2f (Txn: %s)%n", amount, transactionId);
        return true;
    }

    @Override
    public String getTransactionId() {
        return transactionId;
    }
}