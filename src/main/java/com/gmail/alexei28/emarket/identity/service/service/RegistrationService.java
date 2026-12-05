package com.gmail.alexei28.emarket.identity.service.service;

import com.gmail.alexei28.emarket.identity.service.dto.request.RegistrationRequest;
import com.gmail.alexei28.emarket.identity.service.entity.IdentityUser;
import com.gmail.alexei28.emarket.identity.service.repository.IdentityUserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class RegistrationService {
    private final IdentityUserRepository userRepository;
    private final PasswordHashService passwordHashService;
    private final VerificationService verificationService;

    public RegistrationService(IdentityUserRepository userRepository, PasswordHashService passwordHashService, VerificationService verificationService) {
        this.userRepository = userRepository;
        this.passwordHashService = passwordHashService;
        this.verificationService = verificationService;
    }

    /*
    Все три операции выполняются в одной транзакции:
      1. Создание IdentityUser.
      2. Создание EmailVerificationToken.
      3. Создание OutboxEvent.
    */
    @Transactional
    public void register(RegistrationRequest request) {

        String email = normalizeEmail(request.email());

        if (userRepository.existsByEmail(email)) {
            return;
        }

        String passwordHash =
                passwordHashService.hash(request.password());

        IdentityUser user = IdentityUser.create(
                email,
                passwordHash
        );

        userRepository.saveAndFlush(user);

        verificationService.createVerification(user);
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}