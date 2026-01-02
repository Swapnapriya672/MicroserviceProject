package com.app.QuestionService.feign;

import com.app.QuestionService.dto.QuizFeignDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "QUIZ-SERVICE")
public interface QuizClient {

    @GetMapping("/api/quizzes/{quizId}")
    QuizFeignDto getQuiz(@PathVariable Long quizId);
}