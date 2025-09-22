package com.dtm.dtmweb.dto.request_dto;

public record AnswersRequestDto(
        Long no,
        Long questionId,
        String answer
) {
}