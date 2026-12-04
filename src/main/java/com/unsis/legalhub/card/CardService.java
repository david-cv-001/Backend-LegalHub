package com.unsis.legalhub.card;

import com.unsis.legalhub.card.dto.CardRequest;
import com.unsis.legalhub.card.dto.CardResponse;
import com.unsis.legalhub.common.exception.NotFoundException;
import com.unsis.legalhub.subtopic.Subtopic;
import com.unsis.legalhub.subtopic.SubtopicRepository;
import com.unsis.legalhub.topic.Topic;
import com.unsis.legalhub.topic.TopicRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CardService {

    private final CardRepository cardRepository;
    private final TopicRepository topicRepository;
    private final SubtopicRepository subtopicRepository;

    public CardService(
            CardRepository cardRepository,
            TopicRepository topicRepository,
            SubtopicRepository subtopicRepository) {
        this.cardRepository = cardRepository;
        this.topicRepository = topicRepository;
        this.subtopicRepository = subtopicRepository;
    }

    @Transactional
    public CardResponse createForTopic(Long topicId, CardRequest request) {
        Topic topic = topicRepository.findById(topicId)
                .orElseThrow(() -> new NotFoundException("Topic not found"));

        ReinforcementCard card = new ReinforcementCard(
                topic,
                request.title().trim(),
                request.description().trim());
        return CardResponse.from(cardRepository.save(card));
    }

    @Transactional
    public CardResponse createForSubtopic(Long subtopicId, CardRequest request) {
        Subtopic subtopic = subtopicRepository.findById(subtopicId)
                .orElseThrow(() -> new NotFoundException("Subtopic not found"));

        ReinforcementCard card = new ReinforcementCard(
                subtopic,
                request.title().trim(),
                request.description().trim());
        return CardResponse.from(cardRepository.save(card));
    }

    @Transactional
    public CardResponse update(Long cardId, CardRequest request) {
        ReinforcementCard card = cardRepository.findById(cardId)
                .orElseThrow(() -> new NotFoundException("Card not found"));

        card.setTitle(request.title().trim());
        card.setDescription(request.description().trim());
        return CardResponse.from(cardRepository.saveAndFlush(card));
    }

    @Transactional
    public void delete(Long cardId) {
        ReinforcementCard card = cardRepository.findById(cardId)
                .orElseThrow(() -> new NotFoundException("Card not found"));
        cardRepository.delete(card);
    }
}
