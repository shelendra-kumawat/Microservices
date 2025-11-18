package com.quiz.client;

import com.quiz.config.FeignClientConfig;
import lombok.Data;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "question-service", path = "/api/questions",configuration = FeignClientConfig.class)
public interface QuestionClient {
  @GetMapping("/byIds")
  List<QuestionDTO> getByIds(@RequestParam("ids") List<String> ids);

  @Data
  class QuestionDTO {
    private String id;
    private String text;
    private List<String> options;
    private Integer correctIndex;
    private String topic;
    private String difficulty;
  }
}