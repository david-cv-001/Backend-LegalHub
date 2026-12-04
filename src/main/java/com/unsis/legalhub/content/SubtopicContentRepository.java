package com.unsis.legalhub.content;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SubtopicContentRepository extends JpaRepository<SubtopicContent, Long> {

    Optional<SubtopicContent> findBySubtopicId(Long subtopicId);
}
