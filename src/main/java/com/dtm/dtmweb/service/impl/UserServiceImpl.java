package com.dtm.dtmweb.service.impl;

import com.dtm.dtmweb.dto.response_dto.UserResponseDto;
import com.dtm.dtmweb.entity.Subject;
import com.dtm.dtmweb.entity.User;
import com.dtm.dtmweb.exception.UserException;
import com.dtm.dtmweb.repository.SubjectRepository;
import com.dtm.dtmweb.repository.UserRepository;
import com.dtm.dtmweb.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final SubjectRepository subjectRepository;

    public String findSubject(Long id){
        return subjectRepository.findById(id)
                .map(Subject::getName)
                .orElseThrow(() -> new RuntimeException("Subject is not found"));
    }

    @Override
    public UserResponseDto getUserInfo(String secret) {
        User user;
        if (secret.length() == 36) {
            user = userRepository.findByUuid(secret).orElseThrow(() -> new UserException("Foydalanuvchi topilmadi"));
        } else {
            user = userRepository.findBySecret(secret).orElseThrow(() -> new UserException("Foydalanuvchi topilmadi"));
        } 

        UserResponseDto userResponse = UserResponseDto.builder()
                .uuid(user.getUuid())
                .major1Name(findSubject(user.getMajor1Id()))
                .major2Name(findSubject(user.getMajor2Id()))
                .hasAttempted(user.isHasAttempted())
                .build();

        return userResponse;
    }


}
