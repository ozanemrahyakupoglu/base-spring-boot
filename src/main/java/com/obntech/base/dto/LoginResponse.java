package com.obntech.base.dto;

public record LoginResponse(
        String token,
        long expiresIn
) {
}
