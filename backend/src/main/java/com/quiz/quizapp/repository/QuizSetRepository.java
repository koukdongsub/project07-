package com.quiz.quizapp.repository;

import com.quiz.quizapp.entity.QuizSet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuizSetRepository extends JpaRepository<QuizSet, Long> {
    List<QuizSet> findByCategory(String category);
}
