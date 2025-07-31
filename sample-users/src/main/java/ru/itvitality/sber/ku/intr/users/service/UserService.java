package ru.itvitality.sber.ku.intr.users.service;

import ru.itvitality.sber.ku.intr.users.model.User;

import java.util.List;
import java.util.Optional;

/**
 * Сервис управления пользователями
 */
public interface UserService {
    /**
     * Поиск пользователя по логину
     * @param login логин
     * @return Optional c юзером (если есть)
     */
    Optional<User> findByLogin(String login);

    /**
     * Список пользователей
     * @return список
     */
    List<User> list();

}
