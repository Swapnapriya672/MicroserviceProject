package com.app.QuestionService.controller;

import com.app.QuestionService.dto.QuestionRequestDto;
import com.app.QuestionService.dto.QuestionResponseDto;
import com.app.QuestionService.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService service;

    @PostMapping("/addQuestion")
    public QuestionResponseDto add(@RequestBody QuestionRequestDto dto) {
        return service.add(dto);
    }
}
