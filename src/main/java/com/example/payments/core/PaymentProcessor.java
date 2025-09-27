package com.example.payments.core;

public interface PaymentProcessor {
    PaymentReceipt pay(PaymentRequest request) throws PaymentException;
}
