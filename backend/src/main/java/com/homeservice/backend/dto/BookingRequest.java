package com.homeservice.backend.dto;

import com.homeservice.backend.model.Payment;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record BookingRequest(
        @NotNull Long customerId,
        @NotNull Long serviceId,
        @NotNull Long addressId,
        @NotNull Double latitude,
        @NotNull Double longitude,
        @NotNull LocalDateTime scheduleAt,
        String description,
        String imageUrl,
        Payment.PaymentMethod paymentMethod) {
}
