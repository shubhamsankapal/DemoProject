package com.homeservice.backend.dto;

import com.homeservice.backend.model.User;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank String phone,
        @NotBlank String otp,
        String name,
        User.Role role) {
}
