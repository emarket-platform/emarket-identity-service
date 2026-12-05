package com.gmail.alexei28.emarket.identity.service.repository;

import com.gmail.alexei28.emarket.identity.service.entity.OutboxEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OutboxRepository extends JpaRepository<OutboxEvent, UUID> {
}