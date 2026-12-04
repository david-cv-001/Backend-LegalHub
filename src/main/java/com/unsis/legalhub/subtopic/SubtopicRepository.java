package com.unsis.legalhub.subtopic;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubtopicRepository extends JpaRepository<Subtopic, Long> {

    List<Subtopic> findByUnitId(Long unitId);
}
