package com.question.controller;

import com.question.model.Question;
import com.question.service.QuestionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuestionController {
  private final QuestionService service;

  @PostMapping
  public Question create(@Valid @RequestBody Question q){
      System.out.println("Controller hit from question service");
      return service.create(q);
  }

  @PutMapping("/{id}") public Question update(@PathVariable String id, @Valid @RequestBody Question q){
    return service.update(id, q);
  }

  @GetMapping("/byIds")
  public List<Question> getByIds(@RequestParam List<String> ids){ return service.byIds(ids); }
}