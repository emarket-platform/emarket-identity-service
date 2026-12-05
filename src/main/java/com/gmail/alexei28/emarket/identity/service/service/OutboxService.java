package com.gmail.alexei28.emarket.identity.service.service;

import com.gmail.alexei28.emarket.identity.service.entity.OutboxEvent;
import com.gmail.alexei28.emarket.identity.service.repository.OutboxRepository;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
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

    public void addEvent(
            UUID aggregateId,
            Object event,
            String eventType
    ) {
        try {
            String payload = objectMapper.writeValueAsString(event);
            OutboxEvent outboxEvent = OutboxEvent.create(
                    aggregateId,
                    eventType,
                    payload
            );
            outboxRepository.save(outboxEvent);
        } catch (JacksonException exception) {
            throw new IllegalStateException("Failed to serialize outbox event", exception);
        }
    }
}