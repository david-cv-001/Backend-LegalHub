package com.unsis.legalhub.content;

import com.unsis.legalhub.content.dto.ContentRequest;
import com.unsis.legalhub.content.dto.ContentResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin/subtopics/{subtopicId}/content")
@SecurityRequirement(name = "bearerAuth")
public class AdminContentController {

    private final ContentService contentService;

    public AdminContentController(ContentService contentService) {
        this.contentService = contentService;
    }

    @PutMapping
    public ContentResponse upsert(
            @PathVariable Long subtopicId,
            @Valid @RequestBody ContentRequest request) {
        return contentService.upsert(subtopicId, request);
    }
}
