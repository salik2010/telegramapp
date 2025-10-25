package org.example.telegramapp.dto;

import lombok.Data;
import org.example.telegramapp.entity.Role;
import org.example.telegramapp.entity.User;

@Data
public class UserDto {
    private Long id;
    private String username;
    private String phone;
    private String telegramId;
    private Role role;

    public static UserDto from(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setPhone(user.getPhone());
        dto.setTelegramId(user.getTelegramId());
        dto.setRole(user.getRole());
        return dto;
    }
}

