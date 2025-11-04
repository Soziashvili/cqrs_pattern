package ru.example.cqrs_pattern.dto;

import lombok.Data;

@Data
public class CreateUserRequest {
    private String username;
    private String email;
}
