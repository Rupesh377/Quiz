package com.quiz.Quiz.Service;

import com.quiz.Quiz.DTO.QuestionDTO;
import com.quiz.Quiz.Entity.Question;
import com.quiz.Quiz.Repository.QuestionRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuestionService {

    @Autowired
     QuestionRepository questionRepository;
     ModelMapper mapper;

     public QuestionService(QuestionRepository questionRepository, ModelMapper mapper) {
         this.questionRepository = questionRepository;
         this.mapper=mapper;
     }

    public ResponseEntity<List<QuestionDTO>> getAllQuestion() {
         try {
             return new ResponseEntity<>(questionRepository.findAll().stream()
                     .map(question -> mapper
                             .map(question, QuestionDTO.class))
                     .collect(Collectors.toList()), HttpStatus.OK);
         }catch (Exception e){
             e.printStackTrace();
         }
         return new ResponseEntity<>(new ArrayList<>() , HttpStatus.BAD_REQUEST);
    }


    public ResponseEntity<List<QuestionDTO>> AllQuestionByCategory(String category) {
        return new ResponseEntity<>(questionRepository.findByCategory(category)
                .stream().map(question -> mapper
                        .map(question ,QuestionDTO.class)).
                collect(Collectors.toList()), HttpStatus.OK);
    }


    public ResponseEntity<String> AddQuestion(Question question) {

        if(questionRepository.findById(question.getId()).isPresent())
            return new ResponseEntity<>("Question is already there" , HttpStatus.FOUND);
        else {
            questionRepository.save(question);
            return new ResponseEntity<>("Successfully Done",HttpStatus.CREATED);}
    }

    public ResponseEntity<String> DeleteById(int id) {
        if(questionRepository.findById(id).isPresent())
        {
            questionRepository.deleteById(id);
            return new ResponseEntity<>("Deleted" , HttpStatus.OK);
        }
        else
            return new ResponseEntity<>("Not Present" , HttpStatus.NOT_FOUND);
    }
}
