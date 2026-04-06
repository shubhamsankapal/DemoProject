package com.homeservice.backend.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CommissionRequest(@NotNull Long providerUserId, @NotNull @Min(0) @Max(100) Double commissionPercent) {
}
