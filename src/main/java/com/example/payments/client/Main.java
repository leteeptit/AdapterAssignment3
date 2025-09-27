package com.example.payments.client;

import com.example.payments.adapters.KaspiPayAdapter;
import com.example.payments.adapters.PayPalAdapter;
import com.example.payments.adapters.StripeAdapter;
import com.example.payments.core.*;
import com.example.payments.thirdparty.KaspiPaySDK;
import com.example.payments.thirdparty.PayPalSDK;
import com.example.payments.thirdparty.StripeSDK;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        PaymentRequest request = new PaymentRequest(
                "ORDER-1001",
                new BigDecimal("4999.99"),
                "KZT",
                "buyer@example.com"
        );

        run("Stripe", new StripeAdapter(new StripeSDK()), request);
        run("PayPal", new PayPalAdapter(new PayPalSDK()), request);
        run("KaspiPay", new KaspiPayAdapter(new KaspiPaySDK()), request);
    }

    private static void run(String label, PaymentProcessor processor, PaymentRequest request) {
        try {
            System.out.println("== " + label + " ==");
            PaymentReceipt receipt = processor.pay(request);
            System.out.println("OK: " + receipt);
        } catch (PaymentException e) {
            System.err.println("ERROR: " + e.getMessage());
        }
    }
}
