package org.example.lab13final.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRegistrationDTO {
    @NotBlank(message = "Ім'я обов'язкове")
    private String firstName;

    @NotBlank(message = "Прізвище обов'язкове")
    private String lastName;

    @Email(message = "Невірний Email")
    @NotBlank(message = "Email обов'язкове")
    private String email;

    @Size(min = 8, message = "Пароль повинен бути з 8 символів")
    @NotBlank(message = "Пароль обов'язкове")
    private String password;

    @NotBlank(message = "Підтвердження пароля обов'язкове")
    private String confirmPassword;
}
