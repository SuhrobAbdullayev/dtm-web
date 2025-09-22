package com.dtm.dtmweb.controller;

import com.dtm.dtmweb.dto.request_dto.SubjectAnswersRequestDto;
import com.dtm.dtmweb.dto.response_dto.AnswersResponseDto;
import com.dtm.dtmweb.dto.response_dto.SubjectResponseDto;
import com.dtm.dtmweb.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quest")
@RequiredArgsConstructor
public class QuestionsController {

    private final QuestionService questionService;

    @GetMapping("/questions/{secret}")
    public ResponseEntity<List<SubjectResponseDto>> getQuestions(@PathVariable String secret) {
        return ResponseEntity.ok().body(questionService.getQuestions(secret));
    }

    @GetMapping("/check")
    public ResponseEntity<List<AnswersResponseDto>> getQuestions(@PathVariable String secret,
                                                                 @RequestBody List<SubjectAnswersRequestDto> answersRequestDtos) {
        return ResponseEntity.ok().body(questionService.getAnswers(answersRequestDtos, secret));
    }
}
