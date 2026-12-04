package com.unsis.legalhub.topic;

import com.unsis.legalhub.topic.dto.TopicRequest;
import com.unsis.legalhub.topic.dto.TopicResponse;
import com.unsis.legalhub.topic.dto.TopicUpdateRequest;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin/topics")
@SecurityRequirement(name = "bearerAuth")
public class AdminTopicController {

    private final TopicService topicService;

    public AdminTopicController(TopicService topicService) {
        this.topicService = topicService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TopicResponse create(@Valid @RequestBody TopicRequest request) {
        return topicService.create(request);
    }

    @PutMapping("/{topicId}")
    public TopicResponse update(
            @PathVariable Long topicId,
            @Valid @RequestBody TopicUpdateRequest request) {
        return topicService.update(topicId, request);
    }

    @DeleteMapping("/{topicId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long topicId) {
        topicService.delete(topicId);
    }
}
