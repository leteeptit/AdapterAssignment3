package com.example.payments.thirdparty;

import java.math.BigDecimal;
import java.util.UUID;

public class StripeSDK {
    public String charge(BigDecimal amount, String currency, String email) {
        // Возвращаем id транзакции (эмуляция)
        return "STR_" + UUID.randomUUID();
    }
}
