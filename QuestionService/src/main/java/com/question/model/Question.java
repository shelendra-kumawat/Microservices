package com.question.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.*;

import java.util.List;

@Document("questions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Question {
  @Id
  private String id;
  @NotBlank
  private String text;
  @NotEmpty
  private List<String> options;
  @NotNull
  private Integer correctIndex;
  private String topic;
  private String difficulty;
}