package com.app.QuestionService.dto;

import lombok.Data;

@Data
public class QuizFeignDto {
    private Long id;
    private String title;
    private String category;
    private Boolean active;
}
