package com.quiz.service;

import com.quiz.client.QuestionClient;
import com.quiz.model.Quiz;
import com.quiz.repository.QuizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class QuizService {
  private final QuizRepository repo;
  private final QuestionClient questionClient;

  public Quiz create(Quiz q) {
      return repo.save(q);
  }

  public Map<String,Object> getWithQuestions(String id){
      System.out.println("QuizService :: Received ID = " + id);

    Quiz quiz = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
      System.out.println("QuizService :: Quiz loaded from DB = " + quiz);
    List<QuestionClient.QuestionDTO> questions = questionClient.getByIds(quiz.getQuestionIds());
      System.out.println("QuizService :: Questions fetched = " + questions);
    return Map.of("quiz", quiz, "questions", questions);
  }
}