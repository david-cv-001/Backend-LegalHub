package com.unsis.legalhub.card;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CardRepository extends JpaRepository<ReinforcementCard, Long> {

    List<ReinforcementCard> findByTopicIdOrderByIdAsc(Long topicId);

    List<ReinforcementCard> findBySubtopicIdOrderByIdAsc(Long subtopicId);
}
