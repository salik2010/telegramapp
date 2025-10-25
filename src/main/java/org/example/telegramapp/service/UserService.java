package org.example.telegramapp.service;

import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.example.telegramapp.dto.UserDto;
import org.example.telegramapp.entity.Role;
import org.example.telegramapp.entity.User;
import org.example.telegramapp.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Builder
public class UserService {
    private final UserRepository userRepository;

    public UserDto getOrCreateUser(String telegramId) {
        return userRepository.findByTelegramId(telegramId)
                .map(UserDto::from)
                .orElseGet(() -> {
                    User user = User.builder()
                            .telegramId(telegramId)
                            .role(Role.CLIENT)
                            .build();
                    userRepository.save(user);
                    return UserDto.from(user);
                });
    }
}

