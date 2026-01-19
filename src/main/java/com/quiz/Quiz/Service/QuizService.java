package com.quiz.Quiz.Service;

import com.quiz.Quiz.DTO.Response;
import com.quiz.Quiz.Entity.Question;
import com.quiz.Quiz.DTO.QuestionWrapper;
import com.quiz.Quiz.Entity.Quiz;
import com.quiz.Quiz.Repository.QuestionRepository;
import com.quiz.Quiz.Repository.QuizRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizRepository quizRepository;
    @Autowired
    QuestionRepository questionRepository;
    @Autowired
    ModelMapper mapper;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Question> questions = questionRepository.findRandomQuestionByCategory(category , numQ);
        Quiz quiz=new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizRepository.save(quiz);

        return new ResponseEntity<>("Success" , HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(Integer id) {
        Optional<Quiz> quiz = quizRepository.findById(id);
        List<Question> questions=quiz.get().getQuestions();
        List<QuestionWrapper> questionWrappers=new ArrayList<>();
        for(Question q:questions)
        {
            QuestionWrapper qw=new QuestionWrapper(q.getId() , q.getQuestionTitle() , q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
        }
        return new ResponseEntity<>(questionWrappers , HttpStatus.OK);
//        return new ResponseEntity<>(quiz.get().getQuestions()
//                .stream()
//                .map(questions ->mapper
//                        .map(questions , QuestionWrapper.class))
//                .collect(Collectors.toList()),HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        Quiz quiz=quizRepository.findById(id).get();
        List<Question> questions=quiz.getQuestions();
        int right=0;
        int i=0;
        for(Response response: responses)
        {
            if(response.getResponse().equals(questions.get(i).getRightAnswer()))
                right++;
            i++;
        }
        return new ResponseEntity<>(right , HttpStatus.OK);
    }
}
