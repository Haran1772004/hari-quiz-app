package com.backend.interview.hariquizapp.controller;
import com.backend.interview.hariquizapp.model.Question;
import com.backend.interview.hariquizapp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

/**
 * REST Controller for managing the question bank.
 * It handles HTTP requests related to fetching and adding questions.
 * The controller is responsible for handling HTTP concerns (like status codes).
 */
@RestController
@RequestMapping("question") // Base path for all endpoints in this controller
public class QuestionController {

    @Autowired
    QuestionService questionService;

    /**
     * Endpoint to retrieve all questions in the database.
     * URL: GET http://localhost:8080/question/allQuestions
     * @return ResponseEntity containing a list of all Question objects and HTTP status 200 OK.
     */
    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        // Rely on the service to handle business logic and propagate errors (if any).
        // The controller simply wraps the successful data in an OK response.
        List<Question> questions = questionService.getAllQuestions();
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    /**
     * Endpoint to retrieve questions filtered by category.
     * URL: GET http://localhost:8080/question/category/Java
     * @param category The category name, passed as a path variable.
     * @return ResponseEntity containing the filtered list of questions and HTTP status.
     */
    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category) {
        // Assuming the service returns an empty list if no questions are found,
        // or a global exception handler catches errors.
        List<Question> questions = questionService.getQuestionsByCategory(category);
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    /**
     * Endpoint to add a new question to the database.
     * URL: POST http://localhost:8080/question/add
     * Request Body must contain a valid JSON representation of a Question object.
     * @param question The Question object to be saved, deserialized from the request body.
     * @return ResponseEntity with the saved Question object and 201 CREATED status.
     */
    @PostMapping("add")
    public ResponseEntity<Question> addQuestion(@RequestBody Question question) {
        // The service returns the saved object, and the controller sets the 201 CREATED status.
        Question savedQuestion = questionService.addQuestion(question);
        return new ResponseEntity<>(savedQuestion, HttpStatus.CREATED);
    }
}
