package com.app.QuestionService.dto;

import lombok.Data;

@Data
public class QuestionRequestDto {
    private Long quizId;
    private String questionText;
    private String correctOption;
}
