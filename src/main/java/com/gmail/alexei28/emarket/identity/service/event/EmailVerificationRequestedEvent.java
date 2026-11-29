package com.gmail.alexei28.emarket.identity.service.event;

import java.util.UUID;

public record EmailVerificationRequestedEvent(
        UUID userId,
        String email,
        String token
) {

    public static EmailVerificationRequestedEvent create(UUID userId, String email, String token) {
        return new EmailVerificationRequestedEvent(userId, email, token);
    }
}