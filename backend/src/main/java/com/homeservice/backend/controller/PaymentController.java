package com.homeservice.backend.controller;

import com.homeservice.backend.dto.PaymentRequest;
import com.homeservice.backend.model.Payment;
import com.homeservice.backend.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public Payment pay(@Valid @RequestBody PaymentRequest request) {
        return paymentService.createOrUpdate(request);
    }
}
