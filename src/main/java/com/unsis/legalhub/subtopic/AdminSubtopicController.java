package com.unsis.legalhub.subtopic;

import com.unsis.legalhub.subtopic.dto.SubtopicRequest;
import com.unsis.legalhub.subtopic.dto.SubtopicResponse;
import com.unsis.legalhub.subtopic.dto.SubtopicUpdateRequest;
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
@RequestMapping("/api/v1/admin/subtopics")
@SecurityRequirement(name = "bearerAuth")
public class AdminSubtopicController {

    private final SubtopicService subtopicService;

    public AdminSubtopicController(SubtopicService subtopicService) {
        this.subtopicService = subtopicService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SubtopicResponse create(@Valid @RequestBody SubtopicRequest request) {
        return subtopicService.create(request);
    }

    @PutMapping("/{subtopicId}")
    public SubtopicResponse update(
            @PathVariable Long subtopicId,
            @Valid @RequestBody SubtopicUpdateRequest request) {
        return subtopicService.update(subtopicId, request);
    }

    @DeleteMapping("/{subtopicId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long subtopicId) {
        subtopicService.delete(subtopicId);
    }
}
