package com.quiz.Quiz.DTO;

import lombok.*;

@AllArgsConstructor
public class QuestionWrapper {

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


}
