package ru.example.cqrs_pattern.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Data
@Entity
@Builder
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {
    @Id
    private String userId;
    private String username;
    private String email;
    private Instant createdAt;

    public void updateEmail(String newEmail) {
        if (!isValidEmail(newEmail)) {
            throw new IllegalArgumentException("Некорректный email");
        }
        this.email = newEmail;
    }

    private boolean isValidEmail(String email) {
        return email != null && email.contains("@");
    }
}
