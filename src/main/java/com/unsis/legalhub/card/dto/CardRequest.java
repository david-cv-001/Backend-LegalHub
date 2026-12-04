package com.unsis.legalhub.card.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CardRequest(
        @NotBlank(message = "must not be blank")
        @Size(max = 150, message = "size must be less than or equal to 150")
        String title,

        @NotBlank(message = "must not be blank")
        String description
) {
}
