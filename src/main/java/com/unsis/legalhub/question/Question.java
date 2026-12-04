package com.unsis.legalhub.question;

import com.unsis.legalhub.subtopic.Subtopic;
import com.unsis.legalhub.topic.Topic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "questions")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "topic_id")
    private Topic topic;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subtopic_id")
    private Subtopic subtopic;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String reagent;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String explanation;

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("id ASC")
    private List<QuestionOption> options = new ArrayList<>();

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public Question() {
    }

    public Question(Topic topic, String reagent, String explanation) {
        this.topic = topic;
        this.reagent = reagent;
        this.explanation = explanation;
    }

    public Question(Subtopic subtopic, String reagent, String explanation) {
        this.subtopic = subtopic;
        this.reagent = reagent;
        this.explanation = explanation;
    }

    @PrePersist
    void onCreate() {
        createdAt = Instant.now();
        updatedAt = createdAt;
    }

    @PreUpdate
    void onUpdate() {
        updatedAt = Instant.now();
    }

    public void clearOptions() {
        this.options.clear();
    }

    public void addOption(QuestionOption option) {
        option.setQuestion(this);
        this.options.add(option);
    }

    public void replaceOptions(List<QuestionOption> newOptions) {
        clearOptions();
        for (QuestionOption option : newOptions) {
            addOption(option);
        }
    }

    public Long getId() { return id; }
    public Topic getTopic() { return topic; }
    public Subtopic getSubtopic() { return subtopic; }
    public String getReagent() { return reagent; }
    public void setReagent(String reagent) { this.reagent = reagent; }
    public String getExplanation() { return explanation; }
    public void setExplanation(String explanation) { this.explanation = explanation; }
    public List<QuestionOption> getOptions() { return options; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
