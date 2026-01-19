package com.quiz.Quiz.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NonNull
    private String questionTitle;
    @NonNull
    private String option1;
    @NonNull
    private String option2;
    @NonNull
    private String option3;
    @NonNull
    private String option4;
    @NonNull
    private String rightAnswer;

    private String Difficulty;

    private String category;
}
