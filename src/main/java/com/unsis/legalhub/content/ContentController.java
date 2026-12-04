package com.unsis.legalhub.content;

import com.unsis.legalhub.content.dto.ContentAggregateResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/subtopics/{subtopicId}/content")
public class ContentController {

    private final ContentService contentService;

    public ContentController(ContentService contentService) {
        this.contentService = contentService;
    }

    @GetMapping
    public ContentAggregateResponse getAggregate(@PathVariable Long subtopicId) {
        return contentService.getAggregate(subtopicId);
    }
}
