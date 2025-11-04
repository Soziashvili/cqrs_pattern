package ru.example.cqrs_pattern.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.example.cqrs_pattern.command.CreateUserCommand;
import ru.example.cqrs_pattern.command.UpdateUserEmailCommand;
import ru.example.cqrs_pattern.dto.CreateUserRequest;
import ru.example.cqrs_pattern.dto.UpdateEmailRequest;
import ru.example.cqrs_pattern.dto.UserReadModel;
import ru.example.cqrs_pattern.dto.UserResponse;
import ru.example.cqrs_pattern.handlers.UserCommandHandler;
import ru.example.cqrs_pattern.service.UserQueryService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {

    private final UserCommandHandler commandHandler;
    private final UserQueryService queryService;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody CreateUserRequest request) {
        CreateUserCommand command = new CreateUserCommand(request.getUsername(), request.getEmail());
        String userId = commandHandler.handle(command);

        return ResponseEntity.ok(new UserResponse(userId, "Пользователь успешно создан"));
    }

    @PutMapping("/{userId}/email")
    public ResponseEntity<UserResponse> updateEmail(@PathVariable String userId,
                                                    @RequestBody UpdateEmailRequest request) {
        UpdateUserEmailCommand command = new UpdateUserEmailCommand(userId, request.getNewEmail());
        commandHandler.handle(command);

        return ResponseEntity.ok(new UserResponse(userId, "Email пользователя успешно изменен"));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserReadModel> getUser(@PathVariable String userId) {
        UserReadModel user = queryService.getUserById(userId);
        return ResponseEntity.ok(user);
    }

    @GetMapping
    public ResponseEntity<List<UserReadModel>> searchUsers(
            @RequestParam(required = false) String email) {
        List<UserReadModel> users = (email != null)
                ? queryService.searchUsers(email)
                : queryService.getAllUsers();
        return ResponseEntity.ok(users);
    }

}
