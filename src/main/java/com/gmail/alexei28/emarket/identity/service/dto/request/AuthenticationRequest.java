package com.gmail.alexei28.emarket.identity.service.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Identity Service не должен принимать Entity напрямую. Используй отдельные DTO.
public record AuthenticationRequest(
        @NotBlank
        @Email
        @Size(max = 254)
        String email,

        @NotBlank
        @Size(max = 128)
        String password
) {
}