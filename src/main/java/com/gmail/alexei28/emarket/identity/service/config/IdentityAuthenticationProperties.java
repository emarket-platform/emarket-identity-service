package com.gmail.alexei28.emarket.identity.service.config;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;

@Validated
@ConfigurationProperties(prefix = "identity.authentication")
public record IdentityAuthenticationProperties(
        @Min(1)
        int maxFailedAttempts,

        @NotNull
        Duration lockDuration
) {
}