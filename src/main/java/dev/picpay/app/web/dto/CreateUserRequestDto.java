package dev.picpay.app.web.dto;

import dev.picpay.app.enums.UserType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateUserRequestDto(

        @NotBlank(message = "Name is required")
        String name,

        @NotBlank(message = "Document is required")
        String document,

        @Email(message = "Invalid Email")
        @NotBlank(message = "Email is required")
        String email,

        @NotBlank(message = "Password is required")
        String password,

        @NotNull(message = "UserType is required")
        UserType type
) {}