package com.unsis.legalhub.card;

import com.unsis.legalhub.card.dto.CardRequest;
import com.unsis.legalhub.card.dto.CardResponse;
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
public class AdminCardController {

    private final CardService cardService;

    public AdminCardController(CardService cardService) {
        this.cardService = cardService;
    }

    @PostMapping("/topics/{topicId}/cards")
    @ResponseStatus(HttpStatus.CREATED)
    public CardResponse createForTopic(
            @PathVariable Long topicId,
            @Valid @RequestBody CardRequest request) {
        return cardService.createForTopic(topicId, request);
    }

    @PostMapping("/subtopics/{subtopicId}/cards")
    @ResponseStatus(HttpStatus.CREATED)
    public CardResponse createForSubtopic(
            @PathVariable Long subtopicId,
            @Valid @RequestBody CardRequest request) {
        return cardService.createForSubtopic(subtopicId, request);
    }

    @PutMapping("/cards/{cardId}")
    public CardResponse update(
            @PathVariable Long cardId,
            @Valid @RequestBody CardRequest request) {
        return cardService.update(cardId, request);
    }

    @DeleteMapping("/cards/{cardId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long cardId) {
        cardService.delete(cardId);
    }
}
