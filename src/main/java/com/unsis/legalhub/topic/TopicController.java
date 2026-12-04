package com.unsis.legalhub.topic;

import com.unsis.legalhub.topic.dto.TopicResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class TopicController {

    private final TopicService topicService;

    public TopicController(TopicService topicService) {
        this.topicService = topicService;
    }

    @GetMapping("/units/{unitId}/topics")
    public List<TopicResponse> findByUnitId(@PathVariable Long unitId) {
        return topicService.findByUnitId(unitId);
    }

    @GetMapping("/topics/{topicId}")
    public TopicResponse findById(@PathVariable Long topicId) {
        return topicService.findById(topicId);
    }
}
