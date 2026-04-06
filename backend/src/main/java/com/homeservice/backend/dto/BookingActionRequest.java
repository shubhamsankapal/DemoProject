package com.homeservice.backend.dto;

import com.homeservice.backend.model.Booking;
import jakarta.validation.constraints.NotNull;

public record BookingActionRequest(
        @NotNull Long providerId,
        @NotNull Booking.BookingStatus status) {
}
