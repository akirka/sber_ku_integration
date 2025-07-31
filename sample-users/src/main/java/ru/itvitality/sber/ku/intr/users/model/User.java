package ru.itvitality.sber.ku.intr.users.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.jackson.Jacksonized;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Jacksonized
public class User {
    @Schema(name = "Идентификатор", defaultValue = "null")
    private Long id;
    @Schema(name = "Фамилия", defaultValue = "Тестов")
    private String firstName;
    @Schema(name = "Имя", defaultValue = "Тест")
    private String lastName;
    @Schema(name = "Признак активности", defaultValue = "false")
    private boolean active;
    @Schema(name = "Дата рождения")
    private LocalDate birthDate;
}
