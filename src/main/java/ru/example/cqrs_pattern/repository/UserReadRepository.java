package ru.example.cqrs_pattern.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.example.cqrs_pattern.entity.UserReadModelEntity;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserReadRepository extends JpaRepository<UserReadModelEntity, Long> {
    Optional<UserReadModelEntity> findByUserId(String userId);
    List<UserReadModelEntity> findByEmailContaining(String email);
}
