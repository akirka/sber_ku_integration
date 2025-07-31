package ru.itvitality.sber.ku.intr.users.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.itvitality.sber.ku.intr.users.jpa.UserEntity;

import java.util.Optional;

public interface UserJpaRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByLogin(String login);
}
