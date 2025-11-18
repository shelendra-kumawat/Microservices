package com.question.messaging;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class QuestionEventPublisher {
  private final RabbitTemplate rabbitTemplate;
  @Value("${amqp.exchange}") private String exchange;
  @Value("${amqp.routing.created}") private String created;
  @Value("${amqp.routing.updated}") private String updated;

  public void publishCreated(String id){
    rabbitTemplate.convertAndSend(exchange, created, Map.of("type","created","id", id));
  }
  public void publishUpdated(String id){
    rabbitTemplate.convertAndSend(exchange, updated, Map.of("type","updated","id", id));
  }
}