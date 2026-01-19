package com.quiz.Quiz.DTO;

import com.quiz.Quiz.Entity.Question;
import jakarta.persistence.ManyToMany;
import lombok.Data;

import java.util.List;

@Data
public class QuizDTO {
    private Integer id;
    private String title;

    private List<Question> questions;
}
