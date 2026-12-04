package com.unsis.legalhub.question;

import com.unsis.legalhub.common.exception.BadRequestException;
import com.unsis.legalhub.common.exception.NotFoundException;
import com.unsis.legalhub.question.dto.QuestionOptionRequest;
import com.unsis.legalhub.question.dto.QuestionRequest;
import com.unsis.legalhub.question.dto.QuestionResponse;
import com.unsis.legalhub.subtopic.Subtopic;
import com.unsis.legalhub.subtopic.SubtopicRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final SubtopicRepository subtopicRepository;

    public QuestionService(QuestionRepository questionRepository, SubtopicRepository subtopicRepository) {
        this.questionRepository = questionRepository;
        this.subtopicRepository = subtopicRepository;
    }

    @Transactional
    public QuestionResponse create(Long subtopicId, QuestionRequest request) {
        Subtopic subtopic = subtopicRepository.findById(subtopicId)
                .orElseThrow(() -> new NotFoundException("Subtopic not found"));

        validateOptions(request.options());

        Question question = new Question(subtopic, request.reagent().trim(), request.explanation().trim());
        question.replaceOptions(toOptions(request.options()));
        return QuestionResponse.from(questionRepository.save(question));
    }

    @Transactional
    public QuestionResponse update(Long questionId, QuestionRequest request) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new NotFoundException("Question not found"));

        validateOptions(request.options());

        question.setReagent(request.reagent().trim());
        question.setExplanation(request.explanation().trim());
        question.clearOptions();
        questionRepository.flush();
        for (QuestionOption option : toOptions(request.options())) {
            question.addOption(option);
        }

        Question saved = questionRepository.saveAndFlush(question);
        return QuestionResponse.from(saved);
    }

    @Transactional
    public void delete(Long questionId) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new NotFoundException("Question not found"));
        questionRepository.delete(question);
    }

    private void validateOptions(List<QuestionOptionRequest> options) {
        long correctCount = options.stream().filter(option -> Boolean.TRUE.equals(option.isCorrect())).count();
        if (correctCount != 1) {
            throw new BadRequestException("Question must have exactly one correct option");
        }
    }

    private List<QuestionOption> toOptions(List<QuestionOptionRequest> options) {
        return options.stream()
                .map(option -> new QuestionOption(option.optionText().trim(), Boolean.TRUE.equals(option.isCorrect())))
                .toList();
    }
}
