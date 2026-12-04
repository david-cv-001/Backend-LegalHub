package com.unsis.legalhub.card.dto;

import com.unsis.legalhub.card.ReinforcementCard;

public record CardResponse(
        Long id,
        Long subtopicId,
        String title,
        String description
) {
    public static CardResponse from(ReinforcementCard card) {
        return new CardResponse(
                card.getId(),
                card.getSubtopic().getId(),
                card.getTitle(),
                card.getDescription()
        );
    }
}
