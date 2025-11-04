package ru.example.cqrs_pattern.event;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@Data
@AllArgsConstructor
public class UserEmailUpdatedEvent {
    private String userId;
    private String newEmail;
    private Instant createdAt;
}
