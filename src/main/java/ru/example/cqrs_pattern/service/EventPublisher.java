package ru.example.cqrs_pattern.service;

import org.springframework.stereotype.Service;
import ru.example.cqrs_pattern.event.UserCreatedEvent;
import ru.example.cqrs_pattern.event.UserEmailUpdatedEvent;

@Service
public class EventPublisher {

    // Имитация публикации события
    public void publish(UserCreatedEvent event) {
        System.out.println("Событие создания пользователя с id " + event.getUserId() + " опубликовано");
    }

    public void publish(UserEmailUpdatedEvent event) {
        System.out.println("Событие изменения email пользователя с id " + event.getUserId() + " опубликовано");
    }
}
