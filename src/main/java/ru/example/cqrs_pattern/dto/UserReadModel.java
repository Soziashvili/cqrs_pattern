package ru.example.cqrs_pattern.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@Data
@AllArgsConstructor
public class UserReadModel {
    private String username;
    private String email;
    private Instant createdAt;
    private String displayName;
}
