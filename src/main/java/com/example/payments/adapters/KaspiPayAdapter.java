package com.example.payments.adapters;

import com.example.payments.core.*;
import com.example.payments.thirdparty.KaspiPaySDK;

import java.time.Instant;

public class KaspiPayAdapter implements PaymentProcessor {
    private final KaspiPaySDK sdk;
    public KaspiPayAdapter(KaspiPaySDK sdk) { this.sdk = sdk; }

    @Override
    public PaymentReceipt pay(PaymentRequest request) throws PaymentException {
        try {
            double amountKzt = request.amount().doubleValue();
            String txId = sdk.makePayment(request.orderId(), amountKzt, request.customerEmail());
            return new PaymentReceipt("KaspiPay", txId, Instant.now());
        } catch (Exception e) {
            throw new PaymentException("KaspiPay payment failed", e);
        }
    }
}
