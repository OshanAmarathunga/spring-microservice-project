package com.employee.client;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
@Component
public class PaymentClientFallback implements PaymentClient{

    @Override
    public BigDecimal getPayment(Long empId) {
        System.out.println("Payment service is unavailable");
        return BigDecimal.ZERO;
    }
}
