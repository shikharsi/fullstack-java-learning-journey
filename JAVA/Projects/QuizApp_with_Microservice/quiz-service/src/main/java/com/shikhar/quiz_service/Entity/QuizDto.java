package com.shikhar.quiz_service.Entity;

import lombok.Data;

@Data
public class QuizDto {
    String categoryName;
    Integer numQuestion;
    String title;
}
