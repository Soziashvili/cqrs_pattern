package ru.example.cqrs_pattern.handlers;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Component;
import ru.example.cqrs_pattern.command.CreateUserCommand;
import ru.example.cqrs_pattern.command.UpdateUserEmailCommand;
import ru.example.cqrs_pattern.entity.UserEntity;
import ru.example.cqrs_pattern.event.UserCreatedEvent;
import ru.example.cqrs_pattern.event.UserEmailUpdatedEvent;
import ru.example.cqrs_pattern.exception.UserNotFoundException;
import ru.example.cqrs_pattern.repository.UserReadRepository;
import ru.example.cqrs_pattern.repository.UserRepository;
import ru.example.cqrs_pattern.service.EventPublisher;

import java.time.Instant;
import java.util.UUID;

@Data
@Component
@AllArgsConstructor
public class UserCommandHandler {

    private final UserRepository userRepository;
    private final EventPublisher eventPublisher;

    public String handle(CreateUserCommand command) {

        if (command.getUsername() == null || command.getUsername().trim().isEmpty()) {
            throw new IllegalArgumentException("Имя пользователя не может быть пустым");
        }

        String userId = UUID.randomUUID().toString();
        UserEntity user = UserEntity.builder().userId(userId).username(command.getUsername()).email(command.getEmail()).createdAt(Instant.now()).build();

        userRepository.save(user);
        eventPublisher.publish(new UserCreatedEvent(user.getUserId(), command.getUsername(), command.getEmail(), Instant.now()));

        return userId;
    }

    public void handle(UpdateUserEmailCommand command) {
        UserEntity user = userRepository.findByUserId(command.getUserId())
                .orElseThrow(() -> new UserNotFoundException(command.getUserId()));

        user.updateEmail(command.getNewEmail());
        userRepository.save(user);
        eventPublisher.publish(new UserEmailUpdatedEvent(command.getUserId(), command.getNewEmail(), Instant.now()));
    }
}
