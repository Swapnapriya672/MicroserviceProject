package com.app.QuizApp.dto;

import lombok.Data;

@Data
public class QuizResponseDto {
    private Long id;
    private String title;
    private String category;
    private Boolean active;
}
