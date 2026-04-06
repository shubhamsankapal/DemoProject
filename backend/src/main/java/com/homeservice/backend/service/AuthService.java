package com.homeservice.backend.service;

import com.homeservice.backend.dto.LoginRequest;
import com.homeservice.backend.dto.LoginResponse;
import com.homeservice.backend.model.User;
import com.homeservice.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public LoginResponse loginWithOtp(LoginRequest request) {
        if (!"123456".equals(request.otp())) {
            throw new IllegalArgumentException("Invalid OTP. Use 123456 for local testing.");
        }

        User user = userRepository.findByPhone(request.phone())
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setPhone(request.phone());
                    newUser.setName(request.name() != null ? request.name() : "New User");
                    newUser.setRole(request.role() != null ? request.role() : User.Role.CUSTOMER);
                    return userRepository.save(newUser);
                });

        if (Boolean.TRUE.equals(user.getBlocked())) {
            throw new IllegalStateException("User is blocked by admin");
        }

        String token = jwtService.generate(user);
        return new LoginResponse(user.getId(), token, user.getRole(), user.getName());
    }
}
