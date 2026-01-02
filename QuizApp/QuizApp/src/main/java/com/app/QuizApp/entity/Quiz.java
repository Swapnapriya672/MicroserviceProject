package com.app.QuizApp.entity;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "quizzes")
@Data
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String category;
    private Boolean active;
}
