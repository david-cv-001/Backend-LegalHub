package com.unsis.legalhub.question.dto;

import com.unsis.legalhub.question.QuestionOption;

public record QuestionOptionResponse(
        Long id,
        String optionText,
        boolean isCorrect
) {
    public static QuestionOptionResponse from(QuestionOption option) {
        return new QuestionOptionResponse(option.getId(), option.getOptionText(), option.isCorrect());
    }
}
