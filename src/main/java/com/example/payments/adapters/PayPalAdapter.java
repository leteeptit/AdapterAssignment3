package com.example.payments.adapters;

import com.example.payments.core.*;
import com.example.payments.thirdparty.PayPalSDK;

import java.math.BigDecimal;
import java.time.Instant;

public class PayPalAdapter implements PaymentProcessor {
    private final PayPalSDK sdk;
    public PayPalAdapter(PayPalSDK sdk) { this.sdk = sdk; }

    @Override
    public PaymentReceipt pay(PaymentRequest request) throws PaymentException {
        try {
            long cents = toCents(request.amount());
            PayPalSDK.PayPalInvoice invoice =
                    new PayPalSDK.PayPalInvoice(request.orderId(), cents, request.currency(), request.customerEmail());
            String txId = sdk.pay(invoice);
            return new PaymentReceipt("PayPal", txId, Instant.now());
        } catch (Exception e) {
            throw new PaymentException("PayPal payment failed", e);
        }
    }

    private long toCents(BigDecimal amount) {
        return amount.movePointRight(2).longValueExact();
    }
}
