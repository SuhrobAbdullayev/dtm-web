package com.dtm.dtmweb.controller;

import com.dtm.dtmweb.dto.request_dto.UserRequestDto;
import com.dtm.dtmweb.dto.response_dto.UserResponseDto;
import com.dtm.dtmweb.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/login") // <- should be POST instead of GET
    public ResponseEntity<UserResponseDto> getUser(
            @RequestParam(required = false) String uuid,
            @RequestBody(required = false) UserRequestDto userRequestDto) {

        String secret = null;

        if (userRequestDto != null && userRequestDto.secret() != null) {
            secret = userRequestDto.secret();
        } else if (uuid != null) {
            secret = uuid;
        }

        if (secret == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(userService.getUserInfo(secret));
    }

}
