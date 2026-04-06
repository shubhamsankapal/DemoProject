package com.homeservice.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AddressRequest(
        @NotNull Long userId,
        @NotBlank String label,
        @NotBlank String fullAddress,
        @NotNull Double latitude,
        @NotNull Double longitude) {
}
