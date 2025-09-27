package com.example.payments.core;

import java.time.Instant;
import java.util.Objects;

public final class PaymentReceipt {
    private final String provider;
    private final String transactionId;
    private final Instant paidAt;

    public PaymentReceipt(String provider, String transactionId, Instant paidAt) {
        this.provider = Objects.requireNonNull(provider, "provider");
        this.transactionId = Objects.requireNonNull(transactionId, "transactionId");
        this.paidAt = Objects.requireNonNull(paidAt, "paidAt");
    }

    public String provider() { return provider; }
    public String transactionId() { return transactionId; }
    public Instant paidAt() { return paidAt; }

    @Override public String toString() {
        return "PaymentReceipt{provider='%s', txId='%s', paidAt=%s}"
                .formatted(provider, transactionId, paidAt);
    }
}
