package ru.example.cqrs_pattern.command;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateUserCommand {
    private String username;
    private String email;
}
