package com.quiz.messaging;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@Slf4j
public class QuestionUpdateListener {

  @RabbitListener(queues="${amqp.queue.questionUpdates}")
  public void onMessage(Map<String,Object> msg){
    log.info("Question event: {}", msg);
  }
}