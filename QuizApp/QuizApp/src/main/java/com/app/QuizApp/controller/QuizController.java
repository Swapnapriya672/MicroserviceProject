package com.app.QuizApp.controller;

import com.app.QuizApp.dto.QuizRequestDto;
import com.app.QuizApp.dto.QuizResponseDto;
import com.app.QuizApp.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService service;

    @PostMapping("/createQuiz")
    public QuizResponseDto createQuiz(@RequestBody QuizRequestDto quizRequestDto) {
        return service.create(quizRequestDto);
    }

    @GetMapping("/getAllQuizzes")
    public List<QuizResponseDto> getAllQuizzes() {
        return service.getAll();
    }

    @GetMapping("/{quizId}")
    public QuizResponseDto getById(@PathVariable Long quizId) {
        return service.getById(quizId);
    }
}

