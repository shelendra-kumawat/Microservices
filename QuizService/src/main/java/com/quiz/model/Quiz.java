package com.quiz.model;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document("quizzes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Quiz {
    @Id private
    String id;

    @NotBlank
    private String title;

    @NotEmpty
    private List<String> questionIds;
    private String topic;
    private String createdBy;
}
