package ru.example.cqrs_pattern.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.example.cqrs_pattern.dto.UserReadModel;
import ru.example.cqrs_pattern.entity.UserReadModelEntity;
import ru.example.cqrs_pattern.exception.UserNotFoundException;
import ru.example.cqrs_pattern.repository.UserReadRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserQueryService {

    private final UserReadRepository userReadRepository;

    public UserReadModel getUserById(String userId) {
        UserReadModelEntity user = userReadRepository
                .findByUserId(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        return new UserReadModel(
                user.getUsername(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getDisplayName()
        );
    }

    public List<UserReadModel> searchUsers(String emailFilter) {
        List<UserReadModelEntity> entities = userReadRepository.findByEmailContaining(emailFilter);

        return entities.stream().map(user -> new UserReadModel(user.getUsername(), user.getEmail(),
                user.getCreatedAt(), user.getDisplayName())).toList();
    }

    public List<UserReadModel> getAllUsers() {
        List<UserReadModelEntity> entities = userReadRepository.findAll();

        return entities.stream().map(user -> new UserReadModel(user.getUsername(), user.getEmail(),
                user.getCreatedAt(), user.getDisplayName())).toList();
    }
}
