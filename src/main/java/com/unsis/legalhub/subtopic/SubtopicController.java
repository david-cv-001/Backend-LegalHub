package com.unsis.legalhub.subtopic;

import com.unsis.legalhub.subtopic.dto.SubtopicResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class SubtopicController {

    private final SubtopicService subtopicService;

    public SubtopicController(SubtopicService subtopicService) {
        this.subtopicService = subtopicService;
    }

    @GetMapping("/topics/{topicId}/subtopics")
    public List<SubtopicResponse> findByTopicId(@PathVariable Long topicId) {
        return subtopicService.findByTopicId(topicId);
    }

    @GetMapping("/subtopics/{subtopicId}")
    public SubtopicResponse findById(@PathVariable Long subtopicId) {
        return subtopicService.findById(subtopicId);
    }
}
