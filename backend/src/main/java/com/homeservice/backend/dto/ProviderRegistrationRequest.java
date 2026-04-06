package com.homeservice.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProviderRegistrationRequest(
        @NotNull Long userId,
        @NotBlank String aadharNumber,
        @NotBlank String panNumber,
        @NotBlank String documentUrl,
        @NotNull Double latitude,
        @NotNull Double longitude) {
}
