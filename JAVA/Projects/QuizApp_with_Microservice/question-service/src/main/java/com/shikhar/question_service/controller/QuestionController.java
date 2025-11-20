package com.shikhar.question_service.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shikhar.question_service.Entity.QuestionWrapper;
import com.shikhar.question_service.Entity.Questions;
import com.shikhar.question_service.Entity.Response;
import com.shikhar.question_service.services.QuestionService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;



@RestController
@RequestMapping("question")
class QuestionController{
    @Autowired
    QuestionService questionService;

    @Autowired
    Environment environment;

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

    //generate
    //getQuestion(questionID)
    //getScore

    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionForQuiz(@RequestParam String categoryName, @RequestParam Integer numberQues){
        return questionService.getQuestionForQuiz(categoryName,numberQues);
    }

    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(@RequestBody List<Integer> questionIds){
        return questionService.getQuestionFromId(questionIds);
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses){
        System.out.println(environment.getProperty("local.server.port"));
        return questionService.getScore(responses);
    }
}