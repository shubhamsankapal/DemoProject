package com.homeservice.backend.dto;

import jakarta.validation.constraints.NotNull;

public record ProviderApprovalRequest(@NotNull Long providerUserId, @NotNull Boolean approved) {
}
