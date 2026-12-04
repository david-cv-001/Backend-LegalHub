package com.unsis.legalhub.subtopic;

import com.unsis.legalhub.common.exception.BadRequestException;
import com.unsis.legalhub.common.exception.ConflictException;
import com.unsis.legalhub.common.exception.NotFoundException;
import com.unsis.legalhub.subtopic.dto.SubtopicRequest;
import com.unsis.legalhub.subtopic.dto.SubtopicResponse;
import com.unsis.legalhub.subtopic.dto.SubtopicUpdateRequest;
import com.unsis.legalhub.topic.Topic;
import com.unsis.legalhub.topic.TopicRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.regex.Pattern;

@Service
public class SubtopicService {

    private static final Pattern CODE_PATTERN = Pattern.compile("^[0-9]+\\.[0-9]+\\.[0-9]+$");

    private final SubtopicRepository subtopicRepository;
    private final TopicRepository topicRepository;

    public SubtopicService(
            SubtopicRepository subtopicRepository,
            TopicRepository topicRepository) {
        this.subtopicRepository = subtopicRepository;
        this.topicRepository = topicRepository;
    }

    @Transactional(readOnly = true)
    public List<SubtopicResponse> findByTopicId(Long topicId) {
        if (!topicRepository.existsById(topicId)) {
            throw new NotFoundException("Topic not found");
        }
        return subtopicRepository.findByTopicIdOrdered(topicId).stream()
                .map(SubtopicResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public SubtopicResponse findById(Long subtopicId) {
        Subtopic subtopic = subtopicRepository.findById(subtopicId)
                .orElseThrow(() -> new NotFoundException("Subtopic not found"));
        return SubtopicResponse.from(subtopic);
    }

    @Transactional
    public SubtopicResponse create(SubtopicRequest request) {
        Topic topic = topicRepository.findById(request.topicId())
                .orElseThrow(() -> new NotFoundException("Topic not found"));

        String code = request.code().trim();
        String title = request.title().trim();
        validateCodeMatchesTopic(code, topic.getCode());

        if (subtopicRepository.existsByTopicIdAndCode(topic.getId(), code)) {
            throw new ConflictException("A subtopic with this code already exists in the topic");
        }

        Subtopic subtopic = new Subtopic(topic, code, title);
        return SubtopicResponse.from(subtopicRepository.save(subtopic));
    }

    @Transactional
    public SubtopicResponse update(Long subtopicId, SubtopicUpdateRequest request) {
        Subtopic subtopic = subtopicRepository.findById(subtopicId)
                .orElseThrow(() -> new NotFoundException("Subtopic not found"));

        String code = request.code().trim();
        String title = request.title().trim();
        String topicCode = subtopic.getTopic().getCode();
        validateCodeMatchesTopic(code, topicCode);

        Long topicId = subtopic.getTopic().getId();
        if (subtopicRepository.existsByTopicIdAndCodeAndIdNot(topicId, code, subtopicId)) {
            throw new ConflictException("A subtopic with this code already exists in the topic");
        }

        subtopic.setCode(code);
        subtopic.setTitle(title);
        return SubtopicResponse.from(subtopicRepository.saveAndFlush(subtopic));
    }

    @Transactional
    public void delete(Long subtopicId) {
        Subtopic subtopic = subtopicRepository.findById(subtopicId)
                .orElseThrow(() -> new NotFoundException("Subtopic not found"));
        subtopicRepository.delete(subtopic);
    }

    private void validateCodeMatchesTopic(String code, String topicCode) {
        if (!CODE_PATTERN.matcher(code).matches()) {
            throw new BadRequestException(
                    "Subtopic code must have three numeric levels, for example: " + topicCode + ".1");
        }

        String prefix = topicCode + ".";
        if (!code.startsWith(prefix)) {
            throw new BadRequestException(
                    "Subtopic code must start with the topic code prefix '" + prefix + "'");
        }
    }
}
