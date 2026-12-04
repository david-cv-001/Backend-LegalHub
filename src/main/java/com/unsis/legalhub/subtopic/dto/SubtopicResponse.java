package com.unsis.legalhub.subtopic.dto;

import com.unsis.legalhub.subtopic.Subtopic;

import java.time.Instant;

public record SubtopicResponse(
        Long id,
        Long unitId,
        String code,
        String title,
        Instant createdAt,
        Instant updatedAt
) {
    public static SubtopicResponse from(Subtopic subtopic) {
        return new SubtopicResponse(
                subtopic.getId(),
                subtopic.getUnit().getId(),
                subtopic.getCode(),
                subtopic.getTitle(),
                subtopic.getCreatedAt(),
                subtopic.getUpdatedAt()
        );
    }
}
