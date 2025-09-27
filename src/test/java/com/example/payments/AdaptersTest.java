package com.example.payments;

import com.example.payments.adapters.StripeAdapter;
import com.example.payments.core.*;
import com.example.payments.thirdparty.StripeSDK;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class AdaptersTest {
    @Test
    void stripeAdapterReturnsReceipt() throws Exception {
        PaymentProcessor p = new StripeAdapter(new StripeSDK());
        PaymentReceipt r = p.pay(new PaymentRequest("ORD-1", new BigDecimal("100.00"), "KZT", "a@b.c"));
        assertEquals("Stripe", r.provider());
        assertNotNull(r.transactionId());
        assertNotNull(r.paidAt());
    }
}
