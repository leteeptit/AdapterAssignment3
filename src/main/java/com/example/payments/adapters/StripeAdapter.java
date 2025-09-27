package com.example.payments.adapters;

import com.example.payments.core.*;
import com.example.payments.thirdparty.StripeSDK;

import java.time.Instant;

public class StripeAdapter implements PaymentProcessor {
    private final StripeSDK stripe;
    public StripeAdapter(StripeSDK stripe) { this.stripe = stripe; }

    @Override
    public PaymentReceipt pay(PaymentRequest request) throws PaymentException {
        try {
            String txId = stripe.charge(request.amount(), request.currency(), request.customerEmail());
            return new PaymentReceipt("Stripe", txId, Instant.now());
        } catch (Exception e) {
            throw new PaymentException("Stripe payment failed", e);
        }
    }
}
