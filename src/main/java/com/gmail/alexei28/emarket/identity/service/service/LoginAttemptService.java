package com.gmail.alexei28.emarket.identity.service.service;

import com.gmail.alexei28.emarket.identity.service.config.IdentityAuthenticationProperties;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class LoginAttemptService {
    private final IdentityAuthenticationProperties properties;

    public LoginAttemptService(IdentityAuthenticationProperties properties) {
        this.properties = properties;
    }

    public int getMaxFailedAttempts() {
        return properties.maxFailedAttempts();
    }

    public Duration getLockDuration() {
        return properties.lockDuration();
    }
}