package com.homeservice.backend.dto;

import jakarta.validation.constraints.NotNull;

public record BlockUserRequest(@NotNull Long userId, @NotNull Boolean blocked) {
}
