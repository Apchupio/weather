package com.web.weather.model.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthDto(
        @NotBlank(message = "Логин не должен быть пустым")
        @Size(min = 5, max = 25, message = "Логин должен быть размером от 5 до 25 символов")
        String login,
        @NotBlank(message = "пароль не должен быть пустым")
        @Size(min = 5, max = 25, message = "Пароль должен быть размером от 5 до 25 символов")
        String password,
        String repeatPassword
) {
}
