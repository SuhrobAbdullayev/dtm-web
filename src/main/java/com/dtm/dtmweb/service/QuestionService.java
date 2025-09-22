package com.dtm.dtmweb.service;
import com.dtm.dtmweb.dto.request_dto.SubjectAnswersRequestDto;
import com.dtm.dtmweb.dto.response_dto.AnswersResponseDto;
import com.dtm.dtmweb.dto.response_dto.SubjectResponseDto;

import java.util.List;

public interface QuestionService {
    List<SubjectResponseDto> getQuestions(String secret);
    List<AnswersResponseDto>  getAnswers(List<SubjectAnswersRequestDto> answersRequestDtos, String secret);

}
