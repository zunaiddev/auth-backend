package com.oauth.authbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginReq(
        @NotBlank(message = "email must not be null")
        @Size(min = 3, max = 255, message = "email must be between {min} and {max} characters")
        String email,

        @NotBlank(message = "password must not be null")
        @Size(min = 6, max = 255, message = "password must be between {min} and {max} characters")
        String password
) {
}
