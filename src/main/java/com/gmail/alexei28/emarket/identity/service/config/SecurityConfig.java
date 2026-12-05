package com.gmail.alexei28.emarket.identity.service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

import java.security.SecureRandom;

/*
    Это только основа правил доступа. Для реального запуска необходимо подключить выбранный механизм service-to-service
    authentication — mTLS или OAuth2 Resource Server с проверкой service access token.
    Просто .authenticated() без такого механизма недостаточно.
    Отключение CSRF здесь допустимо для stateless service API, если Identity Service не использует браузерную cookie-аутентификацию.
*/
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/actuator/health").permitAll()
                        //.requestMatchers("/internal/**")
                        //.authenticated()
                        .requestMatchers("/internal/**").permitAll() // only for local dev
                        .anyRequest().denyAll()
                )
                .build();
    }

    @Bean
    public SecureRandom secureRandom() {
        return new SecureRandom();
    }
}