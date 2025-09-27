package com.example.payments.thirdparty;

import java.util.UUID;

public class KaspiPaySDK {
    public String makePayment(String orderId, double amountKzt, String email) {
        return "KASPI_" + UUID.randomUUID();
    }
}
