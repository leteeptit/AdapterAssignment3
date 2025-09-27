package com.example.payments.core;

import java.math.BigDecimal;
import java.util.Objects;

public final class PaymentRequest {
    private final String orderId;
    private final BigDecimal amount;
    private final String currency;      // ISO 4217: "KZT", "USD"
    private final String customerEmail;

    public PaymentRequest(String orderId, BigDecimal amount, String currency, String customerEmail) {
        this.orderId = Objects.requireNonNull(orderId, "orderId");
        this.amount = Objects.requireNonNull(amount, "amount");
        this.currency = Objects.requireNonNull(currency, "currency");
        this.customerEmail = Objects.requireNonNull(customerEmail, "customerEmail");
        if (amount.signum() <= 0) throw new IllegalArgumentException("Amount must be positive");
    }

    public String orderId() { return orderId; }
    public BigDecimal amount() { return amount; }
    public String currency() { return currency; }
    public String customerEmail() { return customerEmail; }
}
