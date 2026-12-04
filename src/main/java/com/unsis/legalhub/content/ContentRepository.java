package com.unsis.legalhub.content;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContentRepository extends JpaRepository<Content, Long> {

    Optional<Content> findByTopicId(Long topicId);

    Optional<Content> findBySubtopicId(Long subtopicId);
}
