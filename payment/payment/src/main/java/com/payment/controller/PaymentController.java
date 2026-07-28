package com.payment.controller;

import com.payment.dto.Payment;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PaymentController {

    @GetMapping("/payments")
    public List<Payment> getEmployees() {
        return List.of(
                new Payment(1L, 1l, BigDecimal.valueOf(100),true),
                new Payment(1L, 2l, BigDecimal.valueOf(200),true)
        );
    }

    @GetMapping("/payments/{empId}/amount")
    public BigDecimal getEmployeePayment() {
        return BigDecimal.valueOf(99000);
    }
}
