package com.unsis.legalhub.question.dto;

import com.unsis.legalhub.question.Question;

import java.util.List;

public record QuestionResponse(
        Long id,
        Long topicId,
        Long subtopicId,
        String reagent,
        String explanation,
        List<QuestionOptionResponse> options
) {
    public static QuestionResponse from(Question question) {
        Long topicId = question.getTopic() != null
                ? question.getTopic().getId()
                : question.getSubtopic().getTopic().getId();
        Long subtopicId = question.getSubtopic() != null
                ? question.getSubtopic().getId()
                : null;

        return new QuestionResponse(
                question.getId(),
                topicId,
                subtopicId,
                question.getReagent(),
                question.getExplanation(),
                question.getOptions().stream().map(QuestionOptionResponse::from).toList()
        );
    }
}
