package com.shikhar.quizapp.DAO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shikhar.quizapp.Entity.Quiz;

@Repository
public interface QuizDao extends JpaRepository<Quiz,Integer>{

}
