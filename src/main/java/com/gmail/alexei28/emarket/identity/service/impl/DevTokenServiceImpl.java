package com.gmail.alexei28.emarket.identity.service.impl;

import com.gmail.alexei28.emarket.identity.service.dto.response.AuthenticationResponse;
import com.gmail.alexei28.emarket.identity.service.entity.IdentityUser;
import com.gmail.alexei28.emarket.identity.service.service.TokenService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@Profile("local")
public class DevTokenServiceImpl implements TokenService {

    @Override
    public AuthenticationResponse issueTokens(IdentityUser user) {
        Instant now = Instant.now();
        return new AuthenticationResponse(
                user.getId(),
                "dev-access-token-" + UUID.randomUUID(),
                "dev-refresh-token-" + UUID.randomUUID(),
                "Bearer",
                now.plusSeconds(900)
        );
    }
}