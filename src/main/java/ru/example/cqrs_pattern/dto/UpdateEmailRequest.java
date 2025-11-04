package ru.example.cqrs_pattern.dto;

import lombok.Data;

@Data
public class UpdateEmailRequest {
    private String newEmail;
}
