package com.unsis.legalhub.subtopic;

import com.unsis.legalhub.subtopic.dto.SubtopicResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/units/{unitId}/subtopics")
public class SubtopicController {

    private final SubtopicService subtopicService;

    public SubtopicController(SubtopicService subtopicService) {
        this.subtopicService = subtopicService;
    }

    @GetMapping
    public List<SubtopicResponse> findByUnitId(@PathVariable Long unitId) {
        return subtopicService.findByUnitId(unitId);
    }
}
