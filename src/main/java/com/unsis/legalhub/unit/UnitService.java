package com.unsis.legalhub.unit;

import com.unsis.legalhub.common.exception.BadRequestException;
import com.unsis.legalhub.common.exception.ConflictException;
import com.unsis.legalhub.common.exception.NotFoundException;
import com.unsis.legalhub.subtopic.Subtopic;
import com.unsis.legalhub.subtopic.SubtopicRepository;
import com.unsis.legalhub.unit.dto.UnitRequest;
import com.unsis.legalhub.unit.dto.UnitResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UnitService {

    private final UnitRepository unitRepository;
    private final SubtopicRepository subtopicRepository;

    public UnitService(UnitRepository unitRepository, SubtopicRepository subtopicRepository) {
        this.unitRepository = unitRepository;
        this.subtopicRepository = subtopicRepository;
    }

    @Transactional(readOnly = true)
    public List<UnitResponse> findAll() {
        return unitRepository.findAllByOrderByUnitNumberAsc().stream()
                .map(UnitResponse::from)
                .toList();
    }

    @Transactional
    public UnitResponse create(UnitRequest request) {
        if (unitRepository.existsByUnitNumber(request.unitNumber())) {
            throw new ConflictException("A unit with this number already exists");
        }

        Unit unit = new Unit(request.unitNumber(), request.title().trim(), request.objective().trim());
        return UnitResponse.from(unitRepository.save(unit));
    }

    @Transactional
    public UnitResponse update(Long id, UnitRequest request) {
        Unit unit = unitRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Unit not found"));

        if (unitRepository.existsByUnitNumberAndIdNot(request.unitNumber(), id)) {
            throw new ConflictException("A unit with this number already exists");
        }

        Integer oldNumber = unit.getUnitNumber();
        Integer newNumber = request.unitNumber();

        if (!oldNumber.equals(newNumber)) {
            renumberSubtopics(unit.getId(), oldNumber, newNumber);
            unit.setUnitNumber(newNumber);
        }

        unit.setTitle(request.title().trim());
        unit.setObjective(request.objective().trim());

        return UnitResponse.from(unitRepository.save(unit));
    }

    @Transactional
    public void delete(Long id) {
        Unit unit = unitRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Unit not found"));
        unitRepository.delete(unit);
    }

    private void renumberSubtopics(Long unitId, Integer oldNumber, Integer newNumber) {
        List<Subtopic> subtopics = subtopicRepository.findByUnitId(unitId);
        String oldPrefix = oldNumber + ".";

        for (Subtopic subtopic : subtopics) {
            String code = subtopic.getCode();
            if (!code.startsWith(oldPrefix)) {
                throw new BadRequestException(
                        "Subtopic code '" + code + "' does not match unit number " + oldNumber);
            }
            String suffix = code.substring(oldNumber.toString().length());
            subtopic.setCode(newNumber + suffix);
        }
    }
}
