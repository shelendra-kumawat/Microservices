package com.quiz.config;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AmqpConfig {
  @Value("${amqp.queue.questionUpdates}") private String queueName;

  @Bean Queue questionUpdatesQueue(){ return new Queue(queueName, true); }

  @Bean Binding bindToQuestionExchange(Queue questionUpdatesQueue){
    // Bind to the exchange created by question-service
    return BindingBuilder.bind(questionUpdatesQueue)
      .to(new TopicExchange("question.events")).with("question.*");
  }
}