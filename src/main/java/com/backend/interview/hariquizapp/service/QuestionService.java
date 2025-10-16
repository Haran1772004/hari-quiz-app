package com.backend.interview.hariquizapp.service;

import com.backend.interview.hariquizapp.dao.QuestionDAO;
import com.backend.interview.hariquizapp.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer responsible for all business logic related to the Question entity.
 * It interacts with the QuestionDAO to manage question data.
 */
@Service
public class QuestionService {

    @Autowired
    QuestionDAO questionDAO;

    /**
     * Retrieves all questions from the database.
     * @return A list of all Question objects.
     */
    public List<Question> getAllQuestions() {
        // We let any potential database exceptions propagate up to a global handler,
        // keeping the service logic simple and focused on the business task.
        return questionDAO.findAll();
    }

    /**
     * Retrieves questions filtered by a specific category.
     * @param category The category to filter by.
     * @return A list of Question objects belonging to the specified category.
     */
    public List<Question> getQuestionsByCategory(String category) {
        // Assumes that the findByCategory method exists and is correctly defined in QuestionDAO.
        return questionDAO.findByCategory(category);
    }

    /**
     * Adds a new question to the database.
     * @param question The Question object to be saved.
     * @return The Question object after it has been saved (often includes the generated ID).
     */
    public Question addQuestion(Question question) {
        // The save method handles both creation and updates.
        return questionDAO.save(question);
    }
}

