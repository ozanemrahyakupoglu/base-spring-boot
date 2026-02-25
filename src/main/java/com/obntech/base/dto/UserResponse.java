package com.obntech.base.dto;

import com.obntech.base.entity.User;

public record UserResponse(
        Long id,
        String username,
        String email,
        String role
) {
    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getUsername(), user.getEmail(), user.getRole().name());
    }
}
