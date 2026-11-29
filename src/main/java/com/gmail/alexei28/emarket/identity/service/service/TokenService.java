package com.gmail.alexei28.emarket.identity.service.service;

import com.gmail.alexei28.emarket.identity.service.dto.response.AuthenticationResponse;
import com.gmail.alexei28.emarket.identity.service.entity.IdentityUser;

public interface TokenService {

    AuthenticationResponse issueTokens(IdentityUser user);
}