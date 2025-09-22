package com.dtm.dtmweb.dto.response_dto;

import lombok.Builder;

import java.awt.*;

@Builder
public record AnswersResponseDto(
        Long no,
        Boolean status,
        String correctAnswer,
        String choice
) {
}
