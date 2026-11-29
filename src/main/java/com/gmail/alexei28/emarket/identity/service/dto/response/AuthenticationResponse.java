package com.gmail.alexei28.emarket.identity.service.dto.response;

import java.time.Instant;
import java.util.UUID;

/*
    Здесь токены предназначены только для внутреннего взаимодействия BFF и Identity Service.
    BFF должен сохранить их в серверном хранилище сессий, а не передавать браузеру.
*/
public record AuthenticationResponse(
        UUID userId,
        String accessToken,
        String refreshToken,
        String tokenType,
        Instant accessTokenExpiresAt
) {
}