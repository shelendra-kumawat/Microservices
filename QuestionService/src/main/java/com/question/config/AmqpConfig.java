package com.question.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AmqpConfig {
  @Value("${amqp.exchange}")
  private String exchangeName;
  @Value("${amqp.queue.updates}")
  private String updatesQueue;

  @Bean
  TopicExchange questionExchange(){ return new TopicExchange(exchangeName, true, false); }
  @Bean Queue updatesQueue(){ return new Queue(updatesQueue, true); }
  @Bean Binding bindUpdates(Queue updatesQueue, TopicExchange questionExchange){
    return BindingBuilder.bind(updatesQueue).to(questionExchange).with("question.*");
  }
}