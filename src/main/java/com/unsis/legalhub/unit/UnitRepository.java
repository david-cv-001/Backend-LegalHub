package com.unsis.legalhub.unit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UnitRepository extends JpaRepository<Unit, Long> {

    List<Unit> findAllByOrderByUnitNumberAsc();

    boolean existsByUnitNumber(Integer unitNumber);

    boolean existsByUnitNumberAndIdNot(Integer unitNumber, Long id);

    Optional<Unit> findById(Long id);
}
