package org.example.telegramapp.controller;

import lombok.RequiredArgsConstructor;
import org.example.telegramapp.dto.UserDto;
import org.example.telegramapp.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    private final UserService userService;

    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> getUserByTelegramId(@PathVariable String userId) {
        return ResponseEntity.ok(userService.getOrCreateUser(userId));
    }
}
