package com.unsis.legalhub.topic.dto;

import com.unsis.legalhub.topic.Topic;

import java.time.Instant;

public record TopicResponse(
        Long id,
        Long unitId,
        String code,
        String title,
        Instant createdAt,
        Instant updatedAt
) {
    public static TopicResponse from(Topic topic) {
        return new TopicResponse(
                topic.getId(),
                topic.getUnit().getId(),
                topic.getCode(),
                topic.getTitle(),
                topic.getCreatedAt(),
                topic.getUpdatedAt()
        );
    }
}
