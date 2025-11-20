package com.shikhar.quiz_service.DAO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shikhar.quiz_service.Entity.Quiz;

@Repository
public interface QuizDao extends JpaRepository<Quiz,Integer>{

}
