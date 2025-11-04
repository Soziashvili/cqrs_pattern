package ru.example.cqrs_pattern.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String userId) {
        super("Пользоваель с id " + userId + " не найден");
    }
}
