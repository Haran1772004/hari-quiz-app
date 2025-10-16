package com.backend.interview.hariquizapp.dao;
import com.backend.interview.hariquizapp.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for the Quiz entity.
 * It extends JpaRepository to provide automatic CRUD operations
 * (Create, Read, Update, Delete) for the Quiz entity.
 */
@Repository
public interface QuizDAO extends JpaRepository<Quiz, Integer> {
    // No custom methods are needed here yet, as JpaRepository provides:
    // - save() for creating/updating a quiz
    // - findById() for retrieving a quiz
    // - findAll() for getting all quizzes
    // The complex logic (creating the quiz, calculating score) is handled in QuizService.
}
