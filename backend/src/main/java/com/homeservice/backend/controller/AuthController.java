package com.homeservice.backend.controller;

import com.homeservice.backend.dto.LoginRequest;
import com.homeservice.backend.dto.LoginResponse;
import com.homeservice.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/otp-login")
    public LoginResponse otpLogin(@Valid @RequestBody LoginRequest request) {
        return authService.loginWithOtp(request);
    }
}
