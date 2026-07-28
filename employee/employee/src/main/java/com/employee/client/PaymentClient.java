package com.employee.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.math.BigDecimal;

@FeignClient(
        name = "payment-service",
        fallback = PaymentClientFallback.class
)
public interface PaymentClient {
    @GetMapping("/api/payments/{empId}/amount")
    BigDecimal getPayment(@PathVariable Long empId);
}
