package com.unsis.legalhub.question.dto;

import com.unsis.legalhub.question.Question;

import java.util.List;

public record QuestionResponse(
        Long id,
        Long subtopicId,
        String reagent,
        String explanation,
        List<QuestionOptionResponse> options
) {
    public static QuestionResponse from(Question question) {
        return new QuestionResponse(
                question.getId(),
                question.getSubtopic().getId(),
                question.getReagent(),
                question.getExplanation(),
                question.getOptions().stream().map(QuestionOptionResponse::from).toList()
        );
    }
}
