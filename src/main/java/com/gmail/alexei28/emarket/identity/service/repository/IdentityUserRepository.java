package com.gmail.alexei28.emarket.identity.service.repository;

import com.gmail.alexei28.emarket.identity.service.entity.IdentityUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface IdentityUserRepository extends JpaRepository<IdentityUser, UUID> {

    Optional<IdentityUser> findByEmail(String email);

    // Проверка existsByEmail() полезна для быстрого сценария, но не гарантирует уникальность при конкурентных запросах.
    // Единственный источник гарантии уникальности — UNIQUE INDEX в PostgreSQL.
    boolean existsByEmail(String email);
}