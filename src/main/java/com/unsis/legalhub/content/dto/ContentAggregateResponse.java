package com.unsis.legalhub.content.dto;

import com.unsis.legalhub.card.dto.CardResponse;
import com.unsis.legalhub.question.dto.QuestionResponse;

import java.util.List;

public record ContentAggregateResponse(
        Long topicId,
        Long subtopicId,
        ContentResponse content,
        List<CardResponse> cards,
        List<QuestionResponse> questions
) {
}
