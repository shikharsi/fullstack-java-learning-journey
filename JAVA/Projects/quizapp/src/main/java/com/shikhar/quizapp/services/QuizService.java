package com.shikhar.quizapp.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.shikhar.quizapp.DAO.QuestionDao;
import com.shikhar.quizapp.DAO.QuizDao;
import com.shikhar.quizapp.Entity.QuestionWrapper;
import com.shikhar.quizapp.Entity.Questions;
import com.shikhar.quizapp.Entity.Quiz;
import com.shikhar.quizapp.Entity.Response;

@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Questions> questions = questionDao.findRandomQuestionsByCategory(category,numQ);
        Quiz quiz=new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizDao.save(quiz);
        return new ResponseEntity<>("Success",HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuiz(int id) {
        Optional<Quiz> quiz=quizDao.findById(id);
        List<Questions> questionsFromDb=quiz.get().getQuestions();
        List<QuestionWrapper> questionsForUser=new ArrayList<>();
        for(Questions q:questionsFromDb){
            QuestionWrapper qw=new QuestionWrapper(q.getId(),q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4(),q.getCategory());
            questionsForUser.add(qw);
        }
        return new ResponseEntity<>(questionsForUser,HttpStatus.OK);
    }

    public ResponseEntity<String> submitQuiz(int id, List<Response> responses) {
        Quiz quiz=quizDao.findById(id).get();
        List<Questions> questions=quiz.getQuestions();
        int right=0;
        // System.out.print(questions);
        // System.out.print(responses);
        for(Response r:responses){
            for(Questions q:questions){
                if(r.getId()==q.getId()){
                    if(r.getResponse().equalsIgnoreCase(q.getRightAnswer()))
                        right++;
                }
            }
        }
        return new ResponseEntity<>("Your total score is "+right,HttpStatus.OK);
    }

}
