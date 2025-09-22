package com.dtm.dtmweb.dto.response_dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record QuestionsResponseDto(
        Long no,
        Long questionId,
        String text,
        @JsonProperty("image_url") String imageUrl,
        @JsonProperty("option_a") String  optionA,
        @JsonProperty("option_b") String  optionB,
        @JsonProperty("option_c") String  optionC,
        @JsonProperty("option_d") String  optionD
) {
}
