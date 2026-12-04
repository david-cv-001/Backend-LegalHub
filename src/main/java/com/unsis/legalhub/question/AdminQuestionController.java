package com.unsis.legalhub.question;

import com.unsis.legalhub.question.dto.QuestionRequest;
import com.unsis.legalhub.question.dto.QuestionResponse;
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
@RequestMapping("/api/v1/admin")
@SecurityRequirement(name = "bearerAuth")
public class AdminQuestionController {

    private final QuestionService questionService;

    public AdminQuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping("/topics/{topicId}/questions")
    @ResponseStatus(HttpStatus.CREATED)
    public QuestionResponse createForTopic(
            @PathVariable Long topicId,
            @Valid @RequestBody QuestionRequest request) {
        return questionService.createForTopic(topicId, request);
    }

    @PostMapping("/subtopics/{subtopicId}/questions")
    @ResponseStatus(HttpStatus.CREATED)
    public QuestionResponse createForSubtopic(
            @PathVariable Long subtopicId,
            @Valid @RequestBody QuestionRequest request) {
        return questionService.createForSubtopic(subtopicId, request);
    }

    @PutMapping("/questions/{questionId}")
    public QuestionResponse update(
            @PathVariable Long questionId,
            @Valid @RequestBody QuestionRequest request) {
        return questionService.update(questionId, request);
    }

    @DeleteMapping("/questions/{questionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long questionId) {
        questionService.delete(questionId);
    }
}
