package com.unsis.legalhub.unit.dto;

import com.unsis.legalhub.unit.Unit;

import java.time.Instant;

public record UnitResponse(
        Long id,
        Integer unitNumber,
        String title,
        String objective,
        Instant createdAt,
        Instant updatedAt
) {
    public static UnitResponse from(Unit unit) {
        return new UnitResponse(
                unit.getId(),
                unit.getUnitNumber(),
                unit.getTitle(),
                unit.getObjective(),
                unit.getCreatedAt(),
                unit.getUpdatedAt()
        );
    }
}
