package com.unsis.legalhub.question.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record QuestionRequest(
        @NotBlank(message = "must not be blank")
        String reagent,

        @NotBlank(message = "must not be blank")
        String explanation,

        @NotNull(message = "must not be null")
        @Size(min = 2, max = 4, message = "must have between 2 and 4 options")
        @Valid
        List<QuestionOptionRequest> options
) {
}
