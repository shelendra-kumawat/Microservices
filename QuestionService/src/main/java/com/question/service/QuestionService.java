package com.question.service;

import com.question.messaging.QuestionEventPublisher;
import com.question.model.Question;
import com.question.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {
  private final QuestionRepository repo;
  private final QuestionEventPublisher publisher;

  public Question create(Question q){
    Question saved = repo.save(q);
    publisher.publishCreated(saved.getId());
    return saved;
  }

  public Question update(String id, Question q){
    Question cur = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    cur.setText(q.getText());
    cur.setOptions(q.getOptions());
    cur.setCorrectIndex(q.getCorrectIndex());
    cur.setTopic(q.getTopic());
    cur.setDifficulty(q.getDifficulty());
    Question saved = repo.save(cur);
    publisher.publishUpdated(saved.getId());
    return saved;
  }

  public List<Question> byIds(List<String> ids){ return repo.findByIdIn(ids); }
}