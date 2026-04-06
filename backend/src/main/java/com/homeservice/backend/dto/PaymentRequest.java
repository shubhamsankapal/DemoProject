package com.homeservice.backend.dto;

import com.homeservice.backend.model.Payment;
import jakarta.validation.constraints.NotNull;

public record PaymentRequest(
        @NotNull Long bookingId,
        @NotNull Double amount,
        @NotNull Payment.PaymentMethod method,
        String transactionRef) {
}
