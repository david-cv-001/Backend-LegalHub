package com.unsis.legalhub.subtopic;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SubtopicRepository extends JpaRepository<Subtopic, Long> {

    List<Subtopic> findByUnitId(Long unitId);

    @Query(value = """
            SELECT * FROM subtopics
            WHERE unit_id = :unitId
            ORDER BY string_to_array(code, '.')::int[]
            """, nativeQuery = true)
    List<Subtopic> findByUnitIdOrdered(@Param("unitId") Long unitId);

    boolean existsByUnitIdAndCode(Long unitId, String code);

    boolean existsByUnitIdAndCodeAndIdNot(Long unitId, String code, Long id);
}
