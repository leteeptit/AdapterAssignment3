package com.example.payments.thirdparty;

import java.util.UUID;

public class PayPalSDK {
    public record PayPalInvoice(String id, long cents, String isoCurrency, String email) {}

    public String pay(PayPalInvoice invoice) {
        return "PP_" + UUID.randomUUID();
    }
}
