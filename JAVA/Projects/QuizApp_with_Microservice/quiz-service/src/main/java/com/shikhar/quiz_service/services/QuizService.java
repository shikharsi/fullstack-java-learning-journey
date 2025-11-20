package com.shikhar.quiz_service.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.shikhar.quiz_service.DAO.QuizDao;
import com.shikhar.quiz_service.Entity.QuestionWrapper;
import com.shikhar.quiz_service.Entity.Quiz;
import com.shikhar.quiz_service.Entity.Response;
import com.shikhar.quiz_service.feign.QuizInterface;

@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;

    @Autowired
    QuizInterface quizInteface;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Integer> questions = quizInteface.getQuestionForQuiz(category,numQ).getBody();
        Quiz quiz=new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionsIds(questions);
        quizDao.save(quiz);
        return new ResponseEntity<>("Success",HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuiz(int id) {
        Optional<Quiz> quiz=quizDao.findById(id);
        List<Integer> questionIdsFromDb=quiz.get().getQuestionsIds();
        List<QuestionWrapper> questionsForUser=quizInteface.getQuestionFromId(questionIdsFromDb).getBody();
        return new ResponseEntity<>(questionsForUser,HttpStatus.OK);
    }

    public ResponseEntity<String> submitQuiz(int id, List<Response> responses) {
        int right=quizInteface.getScore(responses).getBody();
        return new ResponseEntity<>("Your total score is "+right,HttpStatus.OK);
    }

}
