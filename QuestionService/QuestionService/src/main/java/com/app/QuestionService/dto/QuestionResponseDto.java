package com.app.QuestionService.dto;

import lombok.Data;

@Data
public class QuestionResponseDto {
    private Long id;
    private Long quizId;
    private String questionText;
}
