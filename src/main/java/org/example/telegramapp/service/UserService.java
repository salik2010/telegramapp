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
        User user = userRepository.findByTelegramId(telegramId)
                .orElseGet(() -> {
                    User newUser = User.builder()
                            .telegramId(telegramId)
                            .username("Новый пользователь")
                            .role(Role.CLIENT)
                            .build();
                    return userRepository.save(newUser);
                });

        return UserDto.from(user);
    }
}

