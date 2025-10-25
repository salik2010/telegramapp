package org.example.telegramapp.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="subscription")
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Пользователь, который оформили подписку
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id") // FK на таблицу users
    private User user;

    private String startDate;

    private String endDate;

    private Boolean active;
}
