package org.example.telegramapp.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // <- обязательное поле @Id

    private String username;

    private String phone;

    private String telegramId;

    @Enumerated(EnumType.STRING)
    private Role role;

    private Boolean subscribed;
}
