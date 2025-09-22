package com.dtm.dtmweb.service.impl;
import com.dtm.dtmweb.dto.request_dto.AnswersRequestDto;
import com.dtm.dtmweb.dto.request_dto.SubjectAnswersRequestDto;
import com.dtm.dtmweb.dto.response_dto.AnswersResponseDto;
import com.dtm.dtmweb.dto.response_dto.QuestionsResponseDto;
import com.dtm.dtmweb.dto.response_dto.SubjectResponseDto;
import com.dtm.dtmweb.entity.Attempt;
import com.dtm.dtmweb.entity.Question;
import com.dtm.dtmweb.entity.Subject;
import com.dtm.dtmweb.entity.User;
import com.dtm.dtmweb.exception.UserException;
import com.dtm.dtmweb.repository.AttemptRepository;
import com.dtm.dtmweb.repository.QuestionRepository;
import com.dtm.dtmweb.repository.SubjectRepository;
import com.dtm.dtmweb.repository.UserRepository;
import com.dtm.dtmweb.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;
    private final SubjectRepository subjectRepository;
    private final AttemptRepository attemptRepository;

    @Override
    public List<SubjectResponseDto> getQuestions(String uuid) {
        User user = userRepository.findByUuid(uuid).orElseThrow(() -> new UserException("The user is not found"));
        List<Long> subjectIds = List.of(
                user.getMajor1Id(),
                user.getMajor2Id(),
                1L, 2L, 3L
        );

        List<SubjectResponseDto> responce = new ArrayList<>();

        for (Long subjectId : subjectIds) {
            Subject subject = subjectRepository.findById(subjectId).orElseThrow(() -> new RuntimeException("The subject is not found"));
            List<Question> questions = questionRepository.findRandomCountBySubjectId(subjectId, subject.getCount());
            List<QuestionsResponseDto> questionsDto = new ArrayList<>();
            long counter = 1;
            for (Question question : questions) {
                questionsDto.add(
                        QuestionsResponseDto.builder()
                                .no(counter++)
                                .questionId(question.getId())
                                .text(question.getText())
                                .imageUrl(question.getImageUrl())
                                .optionA(question.getOptionA())
                                .optionB(question.getOptionB())
                                .optionC(question.getOptionC())
                                .optionD(question.getOptionD())
                                .build()
                );
            }
            responce.add(
                    SubjectResponseDto.builder()
                            .subjectId(subjectId)
                            .subjectName(subject.getName())
                            .build()
            );
        }
        return responce;
    }

    @Override
    public List<AnswersResponseDto> getAnswers(List<SubjectAnswersRequestDto> answersRequestDtos, String secret) {
        User user = userRepository.findBySecret(secret).orElseThrow(() -> new UserException("The user is not found"));
        int subject1Score = 0;
        int subject2Score = 0;
        int matemScore = 0;
        int tarixScore = 0;
        int onaTiliScore = 0;
        String subject1Name = "";
        String subject2Name = "";
        List<AnswersResponseDto> responce = new ArrayList<>();
        for (SubjectAnswersRequestDto subject : answersRequestDtos) {
            int score = 0;
            for (AnswersRequestDto answersRequestDto : subject.answersRequest()){
                Question question = questionRepository.findById(answersRequestDto.questionId()).orElseThrow(() -> new UserException("The question is not found"));
                AnswersResponseDto answerResponce = AnswersResponseDto.builder()
                        .no(answersRequestDto.no())
                        .correctAnswer(question.getCorrectOption())
                        .choice(answersRequestDto.answer())
                        .status(question.getCorrectOption().equalsIgnoreCase(answersRequestDto.answer()))
                        .build();
                responce.add(answerResponce);
                if (question.getCorrectOption().equalsIgnoreCase(answersRequestDto.answer())) {
                    score ++;
                }
            }
            if (subject.subjectId().equals(user.getMajor1Id())){
                subject1Score = score;
                subject1Name = subject.subjectName();
            } else if (subject.subjectId().equals(user.getMajor2Id())) {
                subject2Score = score;
                subject2Name = subject.subjectName();
            } else if (subject.subjectId().equals(1L)) {
                matemScore = score;
            } else if (subject.subjectId().equals(2L)) {
                tarixScore = score;
            } else if (subject.subjectId().equals(3L)) {
                onaTiliScore = score;
            }
        }
        Attempt attempt = new Attempt();
        attempt.setUserId(user.getUserId());
        attempt.setSubject1Name(subject1Name);
        attempt.setSubject2Name(subject2Name);
        attempt.setSubject1Score(subject1Score);
        attempt.setSubject2Score(subject2Score);
        attempt.setMatemScore(matemScore);
        attempt.setTarixScore(tarixScore);
        attempt.setOnaTiliScore(onaTiliScore);
        attemptRepository.save(attempt);
        return responce;
    }
}
