package com.web.weather.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Session {

    @Id
    private String id;

    @ManyToOne()
    @JoinColumn(name = "user_id")
    private User user;

    private LocalDateTime expiresAt;
}
