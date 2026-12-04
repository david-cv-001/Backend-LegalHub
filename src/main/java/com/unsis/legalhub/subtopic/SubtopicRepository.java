package com.unsis.legalhub.subtopic;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SubtopicRepository extends JpaRepository<Subtopic, Long> {

    List<Subtopic> findByTopicId(Long topicId);

    @Query(value = """
            SELECT * FROM subtopics
            WHERE topic_id = :topicId
            ORDER BY string_to_array(code, '.')::int[]
            """, nativeQuery = true)
    List<Subtopic> findByTopicIdOrdered(@Param("topicId") Long topicId);

    boolean existsByTopicIdAndCode(Long topicId, String code);

    boolean existsByTopicIdAndCodeAndIdNot(Long topicId, String code, Long id);
}
