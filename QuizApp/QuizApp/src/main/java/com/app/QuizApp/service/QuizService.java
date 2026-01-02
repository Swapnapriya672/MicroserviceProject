package com.app.QuizApp.service;

import com.app.QuizApp.dto.QuizRequestDto;
import com.app.QuizApp.dto.QuizResponseDto;
import com.app.QuizApp.entity.Quiz;
import com.app.QuizApp.repository.QuizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizResponseDto create(QuizRequestDto quizRequestDto) {
        Quiz quiz = new Quiz();
        BeanUtils.copyProperties(quizRequestDto, quiz);

        Quiz saved = quizRepository.save(quiz);


        QuizResponseDto quizResponseDto = new QuizResponseDto();
        BeanUtils.copyProperties(saved, quizResponseDto);
        return quizResponseDto;
    }

    public List<QuizResponseDto> getAll() {
        return quizRepository.findAll().stream().map(q -> {
            QuizResponseDto quizResponseDto = new QuizResponseDto();
           BeanUtils.copyProperties(q, quizResponseDto);
            return quizResponseDto;
        }).toList();
    }

    public QuizResponseDto getById(Long quizId) {

        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        QuizResponseDto quizResponseDto = new QuizResponseDto();
      BeanUtils.copyProperties(quiz, quizResponseDto);

        return quizResponseDto;
    }
}
