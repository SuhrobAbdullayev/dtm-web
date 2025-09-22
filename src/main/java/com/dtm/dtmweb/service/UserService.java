package com.dtm.dtmweb.service;
import com.dtm.dtmweb.dto.response_dto.UserResponseDto;


public interface UserService{
    UserResponseDto getUserInfo(String secret);
}
