package com.backend.interview.hariquizapp.service;
import com.backend.interview.hariquizapp.dao.QuestionDAO;
import com.backend.interview.hariquizapp.dao.QuizDAO;
import com.backend.interview.hariquizapp.model.Question;
import com.backend.interview.hariquizapp.model.QuestionWrapper;
import com.backend.interview.hariquizapp.model.Quiz;
import com.backend.interview.hariquizapp.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service layer responsible for creating quizzes, managing quiz state,
 * and calculating results upon submission.
 */
@Service
public class QuizService {

    @Autowired
    QuizDAO quizDAO;

    @Autowired
    QuestionDAO questionDAO; // To fetch random questions

    /**
     * Creates a new quiz instance by selecting random questions from the database.
     * @param category The category of questions.
     * @param numQ The desired number of questions.
     * @param title The title of the quiz.
     * @return ResponseEntity with a success message and HTTP status.
     */
    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        try {
            // 1. Fetch random questions based on criteria
            // This method must be defined with a @Query in QuestionDAO
            List<Question> questions = questionDAO.findRandomQuestionsByCategory(category, numQ);

            if (questions.isEmpty()) {
                return new ResponseEntity<>("Failed to create quiz: Not enough questions found for category " + category, HttpStatus.NOT_FOUND);
            }

            // 2. Create the Quiz entity
            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setQuestions(questions);

            // 3. Save the quiz (which includes the list of questions via @ManyToMany)
            quizDAO.save(quiz);

            return new ResponseEntity<>("success", HttpStatus.CREATED);

        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Failed to create quiz due to internal error.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Retrieves the questions for a specific quiz, wrapped for safe client display (no answers).
     * @param id The ID of the quiz.
     * @return ResponseEntity containing a list of QuestionWrapper objects.
     */
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        try {
            // Find the Quiz entity by ID
            Optional<Quiz> quizOptional = quizDAO.findById(id);

            if (quizOptional.isEmpty()) {
                return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);
            }

            Quiz quiz = quizOptional.get();
            List<Question> questionsFromDB = quiz.getQuestions();
            List<QuestionWrapper> questionsForUser = new ArrayList<>();

            // Map Question (with answer) to QuestionWrapper (without answer)
            for (Question q : questionsFromDB) {
                QuestionWrapper qw = new QuestionWrapper(
                        q.getId(),
                        q.getQuestionTitle(),
                        q.getOption1(),
                        q.getOption2(),
                        q.getOption3(),
                        q.getOption4()
                );
                questionsForUser.add(qw);
            }

            return new ResponseEntity<>(questionsForUser, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Calculates the score for a submitted quiz.
     * @param id The ID of the quiz being submitted.
     * @param responses A list of user responses (selected options).
     * @return ResponseEntity containing the final score (Integer).
     */
    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        try {
            // 1. Fetch the original quiz (with answers)
            Optional<Quiz> quizOptional = quizDAO.findById(id);
            if (quizOptional.isEmpty()) {
                return new ResponseEntity<>(0, HttpStatus.NOT_FOUND);
            }

            List<Question> questions = quizOptional.get().getQuestions();

            int right = 0;
            int i = 0; // Index for questions list

            // 2. Iterate through user responses and compare with correct answers
            for (Response response : responses) {
                // Ensure the index is within the bounds of the questions list
                if (i < questions.size()) {
                    if (response.getResponse().equals(questions.get(i).getCorrectAnswer())) {
                        right++;
                    }
                    i++;
                } else {
                    // Handle case where user submitted more responses than questions
                    break;
                }
            }
            return new ResponseEntity<>(right, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(0, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}

