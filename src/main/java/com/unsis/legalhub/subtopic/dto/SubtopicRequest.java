package com.unsis.legalhub.subtopic.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SubtopicRequest(
        @NotNull(message = "must not be null")
        Long topicId,

        @NotBlank(message = "must not be blank")
        @Size(max = 20, message = "size must be less than or equal to 20")
        String code,

        @NotBlank(message = "must not be blank")
        @Size(max = 255, message = "size must be less than or equal to 255")
        String title
) {
}
