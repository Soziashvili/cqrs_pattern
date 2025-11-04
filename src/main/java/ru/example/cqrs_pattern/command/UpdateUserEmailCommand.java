package ru.example.cqrs_pattern.command;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpdateUserEmailCommand {
    private String userId;
    private String newEmail;
}
