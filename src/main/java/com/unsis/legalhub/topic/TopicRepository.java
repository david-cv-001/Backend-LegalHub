package com.unsis.legalhub.topic;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TopicRepository extends JpaRepository<Topic, Long> {

    List<Topic> findByUnitId(Long unitId);

    @Query(value = """
            SELECT * FROM topics
            WHERE unit_id = :unitId
            ORDER BY string_to_array(code, '.')::int[]
            """, nativeQuery = true)
    List<Topic> findByUnitIdOrdered(@Param("unitId") Long unitId);

    boolean existsByUnitIdAndCode(Long unitId, String code);

    boolean existsByUnitIdAndCodeAndIdNot(Long unitId, String code, Long id);
}
