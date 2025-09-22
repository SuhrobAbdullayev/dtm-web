package com.dtm.dtmweb.dto.request_dto;

import java.util.List;

public record SubjectAnswersRequestDto(
        Long subjectId,
        String subjectName,
        List<AnswersRequestDto> answersRequest
) {

}
