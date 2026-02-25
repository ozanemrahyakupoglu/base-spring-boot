package com.obntech.base.service;

import com.obntech.base.dto.UserResponse;
import com.obntech.base.exception.BusinessException;
import com.obntech.base.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse getCurrentUser(String username) {
        return userRepository.findByUsername(username)
                .map(UserResponse::from)
                .orElseThrow(() -> new BusinessException("Kullanıcı bulunamadı: " + username));
    }
}
