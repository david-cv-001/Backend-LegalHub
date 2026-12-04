package com.unsis.legalhub.subtopic;

import com.unsis.legalhub.common.exception.BadRequestException;
import com.unsis.legalhub.common.exception.ConflictException;
import com.unsis.legalhub.common.exception.NotFoundException;
import com.unsis.legalhub.subtopic.dto.SubtopicRequest;
import com.unsis.legalhub.subtopic.dto.SubtopicResponse;
import com.unsis.legalhub.subtopic.dto.SubtopicUpdateRequest;
import com.unsis.legalhub.unit.Unit;
import com.unsis.legalhub.unit.UnitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.regex.Pattern;

@Service
public class SubtopicService {

    private static final Pattern CODE_SEGMENT_PATTERN = Pattern.compile("^[0-9]+(\\.[0-9]+)+$");

    private final SubtopicRepository subtopicRepository;
    private final UnitRepository unitRepository;

    public SubtopicService(SubtopicRepository subtopicRepository, UnitRepository unitRepository) {
        this.subtopicRepository = subtopicRepository;
        this.unitRepository = unitRepository;
    }

    @Transactional(readOnly = true)
    public List<SubtopicResponse> findByUnitId(Long unitId) {
        if (!unitRepository.existsById(unitId)) {
            throw new NotFoundException("Unit not found");
        }
        return subtopicRepository.findByUnitIdOrdered(unitId).stream()
                .map(SubtopicResponse::from)
                .toList();
    }

    @Transactional
    public SubtopicResponse create(SubtopicRequest request) {
        Unit unit = unitRepository.findById(request.unitId())
                .orElseThrow(() -> new NotFoundException("Unit not found"));

        String code = request.code().trim();
        String title = request.title().trim();
        validateCodeMatchesUnit(code, unit.getUnitNumber());

        if (subtopicRepository.existsByUnitIdAndCode(unit.getId(), code)) {
            throw new ConflictException("A subtopic with this code already exists in the unit");
        }

        Subtopic subtopic = new Subtopic(unit, code, title);
        return SubtopicResponse.from(subtopicRepository.save(subtopic));
    }

    @Transactional
    public SubtopicResponse update(Long subtopicId, SubtopicUpdateRequest request) {
        Subtopic subtopic = subtopicRepository.findById(subtopicId)
                .orElseThrow(() -> new NotFoundException("Subtopic not found"));

        String code = request.code().trim();
        String title = request.title().trim();
        Integer unitNumber = subtopic.getUnit().getUnitNumber();
        validateCodeMatchesUnit(code, unitNumber);

        Long unitId = subtopic.getUnit().getId();
        if (subtopicRepository.existsByUnitIdAndCodeAndIdNot(unitId, code, subtopicId)) {
            throw new ConflictException("A subtopic with this code already exists in the unit");
        }

        subtopic.setCode(code);
        subtopic.setTitle(title);
        return SubtopicResponse.from(subtopicRepository.save(subtopic));
    }

    @Transactional
    public void delete(Long subtopicId) {
        Subtopic subtopic = subtopicRepository.findById(subtopicId)
                .orElseThrow(() -> new NotFoundException("Subtopic not found"));
        subtopicRepository.delete(subtopic);
    }

    private void validateCodeMatchesUnit(String code, Integer unitNumber) {
        if (!CODE_SEGMENT_PATTERN.matcher(code).matches()) {
            throw new BadRequestException(
                    "Subtopic code must be hierarchical and numeric, for example: " + unitNumber + ".1");
        }

        String prefix = unitNumber + ".";
        if (!code.startsWith(prefix)) {
            throw new BadRequestException(
                    "Subtopic code must start with the unit number prefix '" + prefix + "'");
        }
    }
}
