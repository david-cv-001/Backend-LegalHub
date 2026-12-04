package com.unsis.legalhub.content.dto;

import com.unsis.legalhub.content.MediaType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ContentRequest(
        @NotBlank(message = "must not be blank")
        String htmlBody,

        String apaReferences,

        String extraData,

        @Size(max = 500, message = "size must be less than or equal to 500")
        String mediaUrl,

        @NotNull(message = "must not be null")
        MediaType mediaType
) {
}
