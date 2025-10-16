package com.backend.interview.hariquizapp.controller;

import com.backend.interview.hariquizapp.model.QuestionWrapper;
import com.backend.interview.hariquizapp.model.Response;
import com.backend.interview.hariquizapp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing Quiz creation and user interactions.
 * It handles the creation of a new quiz instance and the submission of answers.
 */
@RestController
@RequestMapping("quiz") // Base path for all quiz-related endpoints
public class QuizController {

    @Autowired
    QuizService quizService;

    /**
     * Endpoint to create a new quiz instance.
     * URL: POST http://localhost:8080/quiz/create?category=Java&numQ=5&title=Java_Quiz
     * @param category The category of questions to include.
     * @param numQ The number of questions for the quiz.
     * @param title The title for the new quiz.
     * @return ResponseEntity with a success message and HTTP status 201 CREATED.
     */
    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam int numQ, @RequestParam String title) {
        // Calls the service to create the quiz and persist it
        return quizService.createQuiz(category, numQ, title);
    }

    /**
     * Endpoint to get the questions for a specific quiz ID.
     * Note: Returns QuestionWrapper objects to hide the correct answers.
     * URL: GET http://localhost:8080/quiz/get/{id}
     * @param id The ID of the quiz to fetch.
     * @return ResponseEntity containing a list of QuestionWrapper objects and HTTP status 200 OK.
     */
    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable Integer id) {
        return quizService.getQuizQuestions(id);
    }

    /**
     * Endpoint for user to submit their answers and get the score.
     * URL: POST http://localhost:8080/quiz/submit/{id}
     * Request Body must contain a list of Response objects (user's answers).
     * @param id The ID of the quiz being submitted.
     * @param responses List of user responses.
     * @return ResponseEntity containing the final score and HTTP status 200 OK.
     */
    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> responses) {
        return quizService.calculateResult(id, responses);
    }
}

