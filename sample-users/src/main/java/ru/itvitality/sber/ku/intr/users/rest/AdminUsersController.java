package ru.itvitality.sber.ku.intr.users.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.itvitality.sber.ku.intr.users.model.User;
import ru.itvitality.sber.ku.intr.users.service.UserService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class AdminUsersController {
    private final UserService userService;

    @GetMapping("/admin/users")
    @Operation(summary = "Получение списка пользователей")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успешный ответ"),
            @ApiResponse(responseCode = "401", description = "Не аутентифицирован")
    })
    public List<User> list() {
        return userService.list();
    }
}
