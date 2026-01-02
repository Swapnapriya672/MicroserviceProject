package com.app.QuestionService.service;

import com.app.QuestionService.dto.QuestionRequestDto;
import com.app.QuestionService.dto.QuestionResponseDto;
import com.app.QuestionService.entity.Question;
import com.app.QuestionService.feign.QuizClient;
import com.app.QuestionService.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository repository;
    private final QuizClient quizClient;

    public QuestionResponseDto add(QuestionRequestDto dto) {

        // 🔥 FEIGN VALIDATION
        // If quizId does not exist → QUIZ-SERVICE throws 404
        quizClient.getQuiz(dto.getQuizId());

        Question q = new Question();
        BeanUtils.copyProperties(dto,q);

        Question saved = repository.save(q);

        QuestionResponseDto questionResponseDto = new QuestionResponseDto();
        BeanUtils.copyProperties(saved, questionResponseDto);

        return questionResponseDto;
    }
}