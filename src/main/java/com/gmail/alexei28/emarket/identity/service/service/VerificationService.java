package com.gmail.alexei28.emarket.identity.service.service;

import com.gmail.alexei28.emarket.identity.service.entity.EmailVerificationToken;
import com.gmail.alexei28.emarket.identity.service.entity.IdentityUser;
import com.gmail.alexei28.emarket.identity.service.event.EmailVerificationRequestedEvent;
import com.gmail.alexei28.emarket.identity.service.repository.EmailVerificationTokenRepository;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;

@Service
public class VerificationService {
    private final EmailVerificationTokenRepository tokenRepository;
    private final OutboxService outboxService;
    private final SecureRandom secureRandom;

    public VerificationService(EmailVerificationTokenRepository tokenRepository, OutboxService outboxService, SecureRandom secureRandom) {
        this.tokenRepository = tokenRepository;
        this.outboxService = outboxService;
        this.secureRandom = secureRandom;
    }

    public void createVerification(IdentityUser user) {
        String rawToken = generateToken();
        String tokenHash = hashToken(rawToken);
        EmailVerificationToken token =
                EmailVerificationToken.create(
                        user.getId(),
                        tokenHash,
                        Instant.now().plus(Duration.ofHours(24))
                );
        tokenRepository.save(token);
        outboxService.addEvent(
                user.getId(),
                EmailVerificationRequestedEvent.create(
                        user.getId(),
                        user.getEmail(),
                        rawToken
                ),
                "EMAIL_VERIFICATION_REQUESTED"
        );
    }

    private String generateToken() {
        byte[] bytes = new byte[32];
        secureRandom.nextBytes(bytes);
        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
    }

    private String hashToken(String token) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(token.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException("SHA-256 algorithm unavailable", exception);
        }
    }
}