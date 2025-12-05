package com.user.chat.user;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public UserEntity register(String username, String rawPassword, String displayName) {
        // TODO: 實務要檢查重複 & 密碼 hash
        UserEntity user = UserEntity.builder()
                .username(username)
                .password(rawPassword) // TODO: BCrypt
                .displayName(displayName)
                .build();
        return userRepository.save(user);
    }

    public UserEntity login(String username, String rawPassword) {
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // TODO: 驗證密碼 hash
        if (!user.getPassword().equals(rawPassword)) {
            throw new RuntimeException("Invalid password");
        }
        return user;
    }
}

