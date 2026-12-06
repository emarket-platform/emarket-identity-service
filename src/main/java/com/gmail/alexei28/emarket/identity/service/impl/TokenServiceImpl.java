package com.gmail.alexei28.emarket.identity.service.impl;

import com.gmail.alexei28.emarket.identity.service.dto.response.AuthenticationResponse;
import com.gmail.alexei28.emarket.identity.service.entity.IdentityUser;
import com.gmail.alexei28.emarket.identity.service.service.TokenService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("!local")
public class TokenServiceImpl implements TokenService {

    @Override
    public AuthenticationResponse issueTokens(IdentityUser user) {
        // TODO: Generate JWT access token
        // TODO: Generate refresh token
        // TODO: Persist refresh token hash
        throw new UnsupportedOperationException("Token generation is not implemented yet");
    }
}