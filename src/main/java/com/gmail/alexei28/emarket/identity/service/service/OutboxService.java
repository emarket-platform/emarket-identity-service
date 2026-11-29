package com.gmail.alexei28.emarket.identity.service.service;

import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.UUID;

@Service
public class OutboxService {
    private final OutboxRepository outboxRepository;
    private final ObjectMapper objectMapper;

    public OutboxService(OutboxRepository outboxRepository, ObjectMapper objectMapper) {
        this.outboxRepository = outboxRepository;
        this.objectMapper = objectMapper;
    }

    public void addEvent(Object event) {
        try {
            String payload = objectMapper.writeValueAsString(event);
            outboxRepository.save(
                    OutboxEvent.create(
                            UUID.randomUUID(),
                            "EMAIL_VERIFICATION_REQUESTED",
                            payload
                    )
            );

        } catch (JsonProcessingException exception) {
            throw new IllegalStateException(
                    "Failed to serialize outbox event",
                    exception
            );
        }
    }
}