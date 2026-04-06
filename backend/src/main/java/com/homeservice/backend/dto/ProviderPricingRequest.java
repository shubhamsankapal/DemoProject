package com.homeservice.backend.dto;

import jakarta.validation.constraints.NotNull;

public record ProviderPricingRequest(
        @NotNull Long providerUserId,
        @NotNull Long serviceId,
        @NotNull Double price) {
}
