package com.unsis.legalhub.topic;

import com.unsis.legalhub.common.exception.BadRequestException;
import com.unsis.legalhub.common.exception.ConflictException;
import com.unsis.legalhub.common.exception.NotFoundException;
import com.unsis.legalhub.subtopic.Subtopic;
import com.unsis.legalhub.subtopic.SubtopicRepository;
import com.unsis.legalhub.topic.dto.TopicRequest;
import com.unsis.legalhub.topic.dto.TopicResponse;
import com.unsis.legalhub.topic.dto.TopicUpdateRequest;
import com.unsis.legalhub.unit.Unit;
import com.unsis.legalhub.unit.UnitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.regex.Pattern;

@Service
public class TopicService {

    private static final Pattern CODE_PATTERN = Pattern.compile("^[0-9]+\\.[0-9]+$");

    private final TopicRepository topicRepository;
    private final UnitRepository unitRepository;
    private final SubtopicRepository subtopicRepository;

    public TopicService(
            TopicRepository topicRepository,
            UnitRepository unitRepository,
            SubtopicRepository subtopicRepository) {
        this.topicRepository = topicRepository;
        this.unitRepository = unitRepository;
        this.subtopicRepository = subtopicRepository;
    }

    @Transactional(readOnly = true)
    public List<TopicResponse> findByUnitId(Long unitId) {
        if (!unitRepository.existsById(unitId)) {
            throw new NotFoundException("Unit not found");
        }
        return topicRepository.findByUnitIdOrdered(unitId).stream()
                .map(TopicResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public TopicResponse findById(Long topicId) {
        Topic topic = topicRepository.findById(topicId)
                .orElseThrow(() -> new NotFoundException("Topic not found"));
        return TopicResponse.from(topic);
    }

    @Transactional
    public TopicResponse create(TopicRequest request) {
        Unit unit = unitRepository.findById(request.unitId())
                .orElseThrow(() -> new NotFoundException("Unit not found"));

        String code = request.code().trim();
        String title = request.title().trim();
        validateCodeMatchesUnit(code, unit.getUnitNumber());

        if (topicRepository.existsByUnitIdAndCode(unit.getId(), code)) {
            throw new ConflictException("A topic with this code already exists in the unit");
        }

        Topic topic = new Topic(unit, code, title);
        return TopicResponse.from(topicRepository.save(topic));
    }

    @Transactional
    public TopicResponse update(Long topicId, TopicUpdateRequest request) {
        Topic topic = topicRepository.findById(topicId)
                .orElseThrow(() -> new NotFoundException("Topic not found"));

        String code = request.code().trim();
        String title = request.title().trim();
        Integer unitNumber = topic.getUnit().getUnitNumber();
        validateCodeMatchesUnit(code, unitNumber);

        Long unitId = topic.getUnit().getId();
        if (topicRepository.existsByUnitIdAndCodeAndIdNot(unitId, code, topicId)) {
            throw new ConflictException("A topic with this code already exists in the unit");
        }

        String oldCode = topic.getCode();
        if (!oldCode.equals(code)) {
            renumberSubtopics(topic.getId(), oldCode, code);
            topic.setCode(code);
        }

        topic.setTitle(title);
        return TopicResponse.from(topicRepository.saveAndFlush(topic));
    }

    @Transactional
    public void delete(Long topicId) {
        Topic topic = topicRepository.findById(topicId)
                .orElseThrow(() -> new NotFoundException("Topic not found"));
        topicRepository.delete(topic);
    }

    private void renumberSubtopics(Long topicId, String oldTopicCode, String newTopicCode) {
        List<Subtopic> subtopics = subtopicRepository.findByTopicId(topicId);
        String oldPrefix = oldTopicCode + ".";

        for (Subtopic subtopic : subtopics) {
            String code = subtopic.getCode();
            if (!code.startsWith(oldPrefix)) {
                throw new BadRequestException(
                        "Subtopic code '" + code + "' does not match topic code " + oldTopicCode);
            }
            String suffix = code.substring(oldTopicCode.length());
            subtopic.setCode(newTopicCode + suffix);
        }
    }

    private void validateCodeMatchesUnit(String code, Integer unitNumber) {
        if (!CODE_PATTERN.matcher(code).matches()) {
            throw new BadRequestException(
                    "Topic code must have two numeric levels, for example: " + unitNumber + ".1");
        }

        String prefix = unitNumber + ".";
        if (!code.startsWith(prefix)) {
            throw new BadRequestException(
                    "Topic code must start with the unit number prefix '" + prefix + "'");
        }
    }
}
