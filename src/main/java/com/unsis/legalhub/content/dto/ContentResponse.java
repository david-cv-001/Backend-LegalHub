package com.unsis.legalhub.content.dto;

import com.unsis.legalhub.content.Content;
import com.unsis.legalhub.content.MediaType;

import java.time.Instant;

public record ContentResponse(
        Long id,
        String htmlBody,
        String apaReferences,
        String extraData,
        String mediaUrl,
        MediaType mediaType,
        Instant updatedAt
) {
    public static ContentResponse from(Content content) {
        return new ContentResponse(
                content.getId(),
                content.getHtmlBody(),
                content.getApaReferences(),
                content.getExtraData(),
                content.getMediaUrl(),
                content.getMediaType(),
                content.getUpdatedAt()
        );
    }
}
