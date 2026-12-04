package com.unsis.legalhub.topic.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TopicUpdateRequest(
        @NotBlank(message = "must not be blank")
        @Size(max = 20, message = "size must be less than or equal to 20")
        String code,

        @NotBlank(message = "must not be blank")
        @Size(max = 255, message = "size must be less than or equal to 255")
        String title
) {
}
