package com.quiz.controller;

import com.quiz.model.Quiz;
import com.quiz.service.QuizService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/quizzes")
@RequiredArgsConstructor
public class QuizController {
  private final QuizService service;

  @PostMapping
  public Quiz create(@Valid @RequestBody Quiz q){
      return service.create(q);
  }

  @GetMapping("/{id}")
  public Map<String,Object> get(@PathVariable String id)
  {
      System.out.println("controller of quiz service");
    return service.getWithQuestions(id);

  }


}