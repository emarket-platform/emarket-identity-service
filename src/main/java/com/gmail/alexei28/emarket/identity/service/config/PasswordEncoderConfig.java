package com.gmail.alexei28.emarket.identity.service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/*
   Для проверки пароля нужно использовать тот же PasswordEncoder, что и при регистрации.
   Главное — хранить в БД результат encode(), а не исходный пароль.

   Проверка всегда выполняется так:
   passwordEncoder.matches(rawPassword, identityUser.getPasswordHash());

   Не нужно самостоятельно сравнивать хеши или повторно хешировать введённый пароль и сравнивать строки: алгоритмы используют salt.
*/
@Configuration
public class PasswordEncoderConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }
}