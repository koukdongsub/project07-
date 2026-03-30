package com.quiz.quizapp.service;

import com.quiz.quizapp.dto.*;
import com.quiz.quizapp.entity.*;
import com.quiz.quizapp.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizService {

    private final QuizSetRepository quizSetRepo;
    private final QuestionRepository questionRepo;

    public QuizService(QuizSetRepository quizSetRepo, QuestionRepository questionRepo) {
        this.quizSetRepo = quizSetRepo;
        this.questionRepo = questionRepo;
    }

    public List<QuizSetDto> getAllQuizSets() {
        return quizSetRepo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<QuizSetDto> getByCategory(String category) {
        return quizSetRepo.findByCategory(category).stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<QuestionDto> getQuestions(Long quizSetId) {
        return questionRepo.findByQuizSetIdOrderByOrderNum(quizSetId)
            .stream()
            .map(q -> new QuestionDto(q.getId(), q.getQuestionText(), q.getHint(), q.getOrderNum()))
            .collect(Collectors.toList());
    }

    public AnswerResponse checkAnswer(AnswerRequest req) {
        Question q = questionRepo.findById(req.getQuestionId())
            .orElseThrow(() -> new RuntimeException("Question not found"));
        boolean correct = q.getAnswer().trim().equalsIgnoreCase(req.getUserAnswer().trim());
        return new AnswerResponse(
            correct,
            correct ? null : q.getAnswer(),
            correct ? "정답입니다! 🎉" : "오답입니다 😢"
        );
    }

    private QuizSetDto toDto(QuizSet qs) {
        int count = questionRepo.findByQuizSetIdOrderByOrderNum(qs.getId()).size();
        return new QuizSetDto(qs.getId(), qs.getTitle(), qs.getDescription(), qs.getCategory(), qs.getThumbnail(), count);
    }
}
