package com.quiz.quizapp.controller;

import com.quiz.quizapp.dto.*;
import com.quiz.quizapp.service.QuizService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @GetMapping("/quizsets")
    public List<QuizSetDto> getAll() {
        return quizService.getAllQuizSets();
    }

    @GetMapping("/quizsets/category/{category}")
    public List<QuizSetDto> getByCategory(@PathVariable String category) {
        return quizService.getByCategory(category);
    }

    @GetMapping("/quizsets/{id}/questions")
    public List<QuestionDto> getQuestions(@PathVariable Long id) {
        return quizService.getQuestions(id);
    }

    @PostMapping("/answer")
    public ResponseEntity<AnswerResponse> checkAnswer(@RequestBody AnswerRequest req) {
        return ResponseEntity.ok(quizService.checkAnswer(req));
    }
}
