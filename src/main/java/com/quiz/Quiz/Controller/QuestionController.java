package com.quiz.Quiz.Controller;

import com.quiz.Quiz.DTO.QuestionDTO;
import com.quiz.Quiz.Entity.Question;
import com.quiz.Quiz.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("/all")
    public ResponseEntity<List<QuestionDTO>> AllQuestion(){
        return questionService.getAllQuestion();
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<QuestionDTO>> QuestionByCategory(@PathVariable String category)
    {
        return questionService.AllQuestionByCategory(category);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question)
    {
        return questionService.AddQuestion(question);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> DeleteQuestion(@PathVariable int id){
        return questionService.DeleteById(id);
    }
}
