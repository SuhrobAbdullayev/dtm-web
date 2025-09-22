package com.dtm.dtmweb.dto.response_dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.util.List;

@Builder
public record SubjectResponseDto(
        @JsonProperty("subject_id") Long subjectId,
        @JsonProperty("subject_name") String subjectName,
        List<QuestionsResponseDto> questionsResponseDtos

) {
}
