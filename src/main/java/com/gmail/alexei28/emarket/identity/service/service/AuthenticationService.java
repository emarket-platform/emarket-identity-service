package com.gmail.alexei28.emarket.identity.service.service;

import com.gmail.alexei28.emarket.identity.service.dto.request.AuthenticationRequest;
import com.gmail.alexei28.emarket.identity.service.dto.response.AuthenticationResponse;
import com.gmail.alexei28.emarket.identity.service.entity.AccountStatus;
import com.gmail.alexei28.emarket.identity.service.entity.IdentityUser;
import com.gmail.alexei28.emarket.identity.service.exception.AccountLockedException;
import com.gmail.alexei28.emarket.identity.service.exception.AccountNotActiveException;
import com.gmail.alexei28.emarket.identity.service.exception.AuthenticationFailedException;
import com.gmail.alexei28.emarket.identity.service.repository.IdentityUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Locale;

/*
    Именно здесь находится основная бизнес-логика login.

    Алгоритм:
    1. Нормализовать email.
    2. Найти пользователя.
    3. Если пользователь не найден — вернуть общую ошибку аутентификации.
    4. Проверить административную блокировку.
    5. Проверить временную блокировку.
    6. Проверить account_status.
    7. Проверить пароль.
    8. При неправильном пароле увеличить счётчик попыток.
    9. При правильном пароле сбросить счётчик и обновить last_login_at.
    10. Выпустить access и refresh tokens.

 */
@Service
public class AuthenticationService {

    private final IdentityUserRepository identityUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final LoginAttemptService loginAttemptService;
    private final TokenService tokenService;

    public AuthenticationService(
            IdentityUserRepository identityUserRepository,
            PasswordEncoder passwordEncoder,
            LoginAttemptService loginAttemptService,
            TokenService tokenService
    ) {
        this.identityUserRepository = identityUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.loginAttemptService = loginAttemptService;
        this.tokenService = tokenService;
    }

    @Transactional
    public AuthenticationResponse authenticate(
            AuthenticationRequest request
    ) {
        String email = normalizeEmail(request.email());

        IdentityUser user = identityUserRepository
                .findByEmail(email)
                .orElseThrow(AuthenticationFailedException::new);

        Instant now = Instant.now();

        if (user.getAccountStatus() == AccountStatus.LOCKED) {
            throw new AccountLockedException();
        }

        if (user.isTemporarilyLocked(now)) {
            throw new AccountLockedException();
        }

        if (user.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new AccountNotActiveException();
        }

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            user.recordFailedLoginAttempt(
                    loginAttemptService.getMaxFailedAttempts(),
                    loginAttemptService.getLockDuration(),
                    now
            );
            throw new AuthenticationFailedException();
        }
        user.recordSuccessfulLogin(now);
        return tokenService.issueTokens(user);
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}