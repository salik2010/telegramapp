package org.example.telegramapp.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="slots")
public class Slots {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    // Внешний ключ на услугу
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_id") // это будет колонка service_id в таблице slots
    private Services service;

    private Integer day_of_week;

    private String start_time;

    private String end_time;
}
