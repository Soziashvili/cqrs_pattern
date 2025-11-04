package ru.example.cqrs_pattern.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Data
@Entity
@Table(name = "user_read_model")
public class UserReadModelEntity {
    @Id
    private String userId;
    private String username;
    private String email;
    private Instant createdAt;
    private String displayName;
}
