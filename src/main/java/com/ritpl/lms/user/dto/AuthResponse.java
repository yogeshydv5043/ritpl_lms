package com.ritpl.lms.user.dto;

public record AuthResponse(
        String accessToken,
        String refreshToken,
        long expiresIn
) {}
