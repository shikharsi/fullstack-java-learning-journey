package com.shikhar.quizapp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shikhar.quizapp.Entity.Questions;
import com.shikhar.quizapp.services.QuestionService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;



@RestController
@RequestMapping("question")
class QuestionController{
    @Autowired
    QuestionService questionService;

    @GetMapping("allQuestion")
    public ResponseEntity<List<Questions>> allQuestions(){
        return questionService.getAllQuestions();
    }

    @GetMapping("category/{cate}")
    public ResponseEntity<List<Questions>> getQuestionsByCaregories(@PathVariable("cate") String category){
        return questionService.getQuestionByCategory(category);
    }

    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Questions ques){
        return questionService.addQuestion(ques);
    }

    @PostMapping("update")
    public ResponseEntity<String> updateQuestion(@RequestBody Questions ques){
        return questionService.updateQuestion(ques);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> updateQuestion(@PathVariable int id){
        return questionService.deleteQuestion(id);
    }
}