package com.obntech.base.dto;

public record RegisterRequest(
        String username,
        String email,
        String password
) {
}
