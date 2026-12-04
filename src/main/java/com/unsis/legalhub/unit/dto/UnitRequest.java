package com.unsis.legalhub.unit.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UnitRequest(
        @NotNull(message = "must not be null")
        @Min(value = 1, message = "must be greater than or equal to 1")
        Integer unitNumber,

        @NotBlank(message = "must not be blank")
        @Size(max = 255, message = "size must be less than or equal to 255")
        String title,

        @NotBlank(message = "must not be blank")
        String objective
) {
}
