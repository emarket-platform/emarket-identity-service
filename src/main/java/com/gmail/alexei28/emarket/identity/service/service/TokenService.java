package com.gmail.alexei28.emarket.identity.service.service;

import com.gmail.alexei28.emarket.identity.service.dto.response.AuthenticationResponse;
import com.gmail.alexei28.emarket.identity.service.entity.IdentityUser;

/*
    Реализация должна выполнять следующие действия:

    issueTokens(user)
        |
        +-- Generate access JWT
        |
        +-- Generate cryptographically secure refresh token
        |
        +-- Hash refresh token
        |
        +-- Persist refresh token hash and session metadata
        |
        +-- Return raw tokens to BFF

     При этом сохранение refresh token и успешный login должны быть согласованы транзакционно.
     Если выпуск или сохранение refresh token завершились ошибкой, не следует считать login успешно завершённым.
*/
public interface TokenService {

    AuthenticationResponse issueTokens(IdentityUser user);
}