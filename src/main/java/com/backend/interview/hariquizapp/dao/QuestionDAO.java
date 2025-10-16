package com.backend.interview.hariquizapp.dao;
import com.backend.interview.hariquizapp.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for the Question entity.
 * Provides standard CRUD operations via JpaRepository.
 */
@Repository
public interface QuestionDAO extends JpaRepository<Question, Integer> {

    /**
     * Finds a list of questions filtered by a specific category.
     * This method name automatically generates the necessary SQL query.
     * @param category The category to filter questions by.
     * @return A list of Question objects.
     */
    List<Question> findByCategory(String category);

    /**
     * Selects a random number of questions from a specific category.
     * Note: ORDER BY RAND() is highly database-specific (MySQL/H2) and can be slow on large tables.
     * The :numQ parameter is passed to the LIMIT clause to restrict the number of results.
     * @param category The category to select questions from.
     * @param numQ The maximum number of random questions to return.
     * @return A list of randomly selected Question objects.
     */
    @Query(value = "SELECT * FROM question q WHERE q.category=:category ORDER BY RAND() LIMIT :numQ", nativeQuery = true)
    List<Question> findRandomQuestionsByCategory(String category, Integer numQ);
}
