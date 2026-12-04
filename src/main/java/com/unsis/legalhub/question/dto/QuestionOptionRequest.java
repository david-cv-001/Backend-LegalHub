package com.unsis.legalhub.question.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record QuestionOptionRequest(
        @NotBlank(message = "must not be blank")
        String optionText,

        @NotNull(message = "must not be null")
        Boolean isCorrect
) {
}
