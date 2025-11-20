package com.shikhar.question_service.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.shikhar.question_service.DAO.QuestionDao;
import com.shikhar.question_service.Entity.QuestionWrapper;
import com.shikhar.question_service.Entity.Questions;
import com.shikhar.question_service.Entity.Response;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<Questions>> getAllQuestions() {
            try{
                return new ResponseEntity<>(questionDao.findAll(),HttpStatus.OK);
            }
            catch(Exception e){
                e.printStackTrace();
                return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
            }
    }

    public ResponseEntity<List<Questions>> getQuestionByCategory(String category) {
        try{
            return new ResponseEntity<>(questionDao.findByCategory(category),HttpStatus.OK);
        }
        catch(Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<String> addQuestion(Questions ques) {
        try{
            questionDao.save(ques);
            return new ResponseEntity<>("Question added Successfully",HttpStatus.CREATED);
        }
        catch(Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<List<Integer>> getQuestionForQuiz(String categoryName, Integer numberQues) {
        List<Integer> questions = questionDao.findRandomQuestionsByCategory(categoryName,numberQues);
        return new ResponseEntity<>(questions,HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(List<Integer> questionIds) {
        List<Questions> questionsFromDb=questionDao.findAllById(questionIds);
        List<QuestionWrapper> questionsForUser=new ArrayList<>();
        for(Questions q:questionsFromDb){
            QuestionWrapper qw=new QuestionWrapper(q.getId(),q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4(),q.getCategory());
            questionsForUser.add(qw);
        }
        return new ResponseEntity<>(questionsForUser,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
        int right=0;
        for(Response response: responses){
            Questions q=questionDao.findById(response.getId()).get();
            if(q.getRightAnswer().equals(response.getResponse())){
                right++;
            }
        }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }





}
