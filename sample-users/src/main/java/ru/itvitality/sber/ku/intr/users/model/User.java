package ru.itvitality.sber.ku.intr.users.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.jackson.Jacksonized;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Jacksonized
public class User {
    @Schema(description = "Идентификатор", defaultValue = "null")
    private Long id;
    @Schema(description = "Фамилия", defaultValue = "Тестов")
    private String firstName;
    @Schema(description = "Имя", defaultValue = "Тест")
    private String lastName;
    @Schema(description = "Признак активности", defaultValue = "false")
    private boolean active;
    @Schema(description = "Дата рождения")
    private LocalDate birthDate;
    @Schema(description = "Имя пользователя", defaultValue = "username")
    private String login;
    @Schema(description = "Пароль пользователя", defaultValue = "password")
    private String password;
}
