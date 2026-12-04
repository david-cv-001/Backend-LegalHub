package com.unsis.legalhub.question;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByTopicIdOrderByIdAsc(Long topicId);

    List<Question> findBySubtopicIdOrderByIdAsc(Long subtopicId);
}
