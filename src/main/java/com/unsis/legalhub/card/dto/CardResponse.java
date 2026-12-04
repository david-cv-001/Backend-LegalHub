package com.unsis.legalhub.card.dto;

import com.unsis.legalhub.card.ReinforcementCard;

public record CardResponse(
        Long id,
        Long topicId,
        Long subtopicId,
        String title,
        String description
) {
    public static CardResponse from(ReinforcementCard card) {
        Long topicId = card.getTopic() != null
                ? card.getTopic().getId()
                : card.getSubtopic().getTopic().getId();
        Long subtopicId = card.getSubtopic() != null
                ? card.getSubtopic().getId()
                : null;

        return new CardResponse(
                card.getId(),
                topicId,
                subtopicId,
                card.getTitle(),
                card.getDescription()
        );
    }
}
