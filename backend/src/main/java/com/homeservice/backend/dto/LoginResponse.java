package com.homeservice.backend.dto;

import com.homeservice.backend.model.User;

public record LoginResponse(Long userId, String token, User.Role role, String name) {
}
