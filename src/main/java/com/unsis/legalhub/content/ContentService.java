package com.unsis.legalhub.content;

import com.unsis.legalhub.card.CardRepository;
import com.unsis.legalhub.card.dto.CardResponse;
import com.unsis.legalhub.common.exception.BadRequestException;
import com.unsis.legalhub.common.exception.NotFoundException;
import com.unsis.legalhub.content.dto.ContentAggregateResponse;
import com.unsis.legalhub.content.dto.ContentRequest;
import com.unsis.legalhub.content.dto.ContentResponse;
import com.unsis.legalhub.question.QuestionRepository;
import com.unsis.legalhub.question.dto.QuestionResponse;
import com.unsis.legalhub.subtopic.Subtopic;
import com.unsis.legalhub.subtopic.SubtopicRepository;
import com.unsis.legalhub.topic.Topic;
import com.unsis.legalhub.topic.TopicRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URI;
import java.util.List;

@Service
public class ContentService {

    private final TopicRepository topicRepository;
    private final SubtopicRepository subtopicRepository;
    private final ContentRepository contentRepository;
    private final CardRepository cardRepository;
    private final QuestionRepository questionRepository;

    public ContentService(
            TopicRepository topicRepository,
            SubtopicRepository subtopicRepository,
            ContentRepository contentRepository,
            CardRepository cardRepository,
            QuestionRepository questionRepository) {
        this.topicRepository = topicRepository;
        this.subtopicRepository = subtopicRepository;
        this.contentRepository = contentRepository;
        this.cardRepository = cardRepository;
        this.questionRepository = questionRepository;
    }

    @Transactional(readOnly = true)
    public ContentAggregateResponse getSubtopicAggregate(Long subtopicId) {
        Subtopic subtopic = subtopicRepository.findById(subtopicId)
                .orElseThrow(() -> new NotFoundException("Subtopic not found"));

        ContentResponse content = contentRepository.findBySubtopicId(subtopicId)
                .map(ContentResponse::from)
                .orElse(null);

        List<CardResponse> cards = cardRepository.findBySubtopicIdOrderByIdAsc(subtopicId).stream()
                .map(CardResponse::from)
                .toList();

        List<QuestionResponse> questions = questionRepository.findBySubtopicIdOrderByIdAsc(subtopicId).stream()
                .map(QuestionResponse::from)
                .toList();

        return new ContentAggregateResponse(
                subtopic.getTopic().getId(),
                subtopicId,
                content,
                cards,
                questions);
    }

    @Transactional(readOnly = true)
    public ContentAggregateResponse getTopicAggregate(Long topicId) {
        if (!topicRepository.existsById(topicId)) {
            throw new NotFoundException("Topic not found");
        }

        ContentResponse content = contentRepository.findByTopicId(topicId)
                .map(ContentResponse::from)
                .orElse(null);

        List<CardResponse> cards = cardRepository.findByTopicIdOrderByIdAsc(topicId).stream()
                .map(CardResponse::from)
                .toList();

        List<QuestionResponse> questions = questionRepository.findByTopicIdOrderByIdAsc(topicId).stream()
                .map(QuestionResponse::from)
                .toList();

        return new ContentAggregateResponse(topicId, null, content, cards, questions);
    }

    @Transactional
    public ContentResponse upsertForSubtopic(Long subtopicId, ContentRequest request) {
        Subtopic subtopic = subtopicRepository.findById(subtopicId)
                .orElseThrow(() -> new NotFoundException("Subtopic not found"));

        Content content = contentRepository.findBySubtopicId(subtopicId)
                .orElseGet(() -> new Content(subtopic));

        return save(content, request);
    }

    @Transactional
    public ContentResponse upsertForTopic(Long topicId, ContentRequest request) {
        Topic topic = topicRepository.findById(topicId)
                .orElseThrow(() -> new NotFoundException("Topic not found"));

        Content content = contentRepository.findByTopicId(topicId)
                .orElseGet(() -> new Content(topic));

        return save(content, request);
    }

    private ContentResponse save(Content content, ContentRequest request) {
        validateMedia(request);

        content.setHtmlBody(request.htmlBody().trim());
        content.setApaReferences(normalizeOptional(request.apaReferences()));
        content.setExtraData(normalizeOptional(request.extraData()));
        content.setMediaType(request.mediaType());

        if (request.mediaType() == MediaType.NONE) {
            content.setMediaUrl(null);
        } else {
            content.setMediaUrl(request.mediaUrl().trim());
        }

        return ContentResponse.from(contentRepository.saveAndFlush(content));
    }

    private void validateMedia(ContentRequest request) {
        MediaType mediaType = request.mediaType();
        if (mediaType == null) {
            throw new BadRequestException("mediaType must not be null");
        }

        if (mediaType == MediaType.NONE) {
            return;
        }

        String mediaUrl = request.mediaUrl();
        if (mediaUrl == null || mediaUrl.isBlank()) {
            throw new BadRequestException("mediaUrl is required when mediaType is IMAGE or VIDEO");
        }

        String trimmed = mediaUrl.trim();
        try {
            URI uri = URI.create(trimmed);
            if (uri.getScheme() == null || uri.getHost() == null) {
                throw new BadRequestException("mediaUrl must be a valid URL");
            }
            String scheme = uri.getScheme().toLowerCase();
            if (!scheme.equals("http") && !scheme.equals("https")) {
                throw new BadRequestException("mediaUrl must use http or https");
            }
        } catch (IllegalArgumentException exception) {
            throw new BadRequestException("mediaUrl must be a valid URL");
        }
    }

    private String normalizeOptional(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
