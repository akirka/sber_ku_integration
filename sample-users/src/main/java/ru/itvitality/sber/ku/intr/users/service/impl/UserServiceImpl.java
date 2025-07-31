package ru.itvitality.sber.ku.intr.users.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.itvitality.sber.ku.intr.users.jpa.UserEntity;
import ru.itvitality.sber.ku.intr.users.model.User;
import ru.itvitality.sber.ku.intr.users.repository.UserJpaRepository;
import ru.itvitality.sber.ku.intr.users.service.UserService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserJpaRepository userRepository;

    @Override
    public Optional<User> findByLogin(String login) {
        return userRepository.findByLogin(login)
                .map(this::mapToUser);
    }

    @Override
    public List<User> list() {
        return userRepository.findAll()
                .stream().map(this::mapToUser)
                .collect(Collectors.toList());
    }

    private User mapToUser(UserEntity userEntity) {
        return User.builder()
                .id(userEntity.getId())
                .login(userEntity.getLogin())
                .password(userEntity.getPassword())
                .birthDate(userEntity.getBirthDate())
                .firstName(userEntity.getFirstName())
                .lastName(userEntity.getLastName())
                .active(userEntity.isActive())
                .build();
    }


}
