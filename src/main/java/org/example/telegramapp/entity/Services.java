package org.example.telegramapp.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="services")
public class Services {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // <- обязательное поле @Id

    private String name;

    private String time;

    private String price;

    private String description;

    // Владелец услуги (админ)
    @ManyToOne(fetch = FetchType.LAZY)  // многие сервисы могут принадлежать одному пользователю
    @JoinColumn(name = "owner_id")      // имя колонки в таблице services
    private User owner;
}
