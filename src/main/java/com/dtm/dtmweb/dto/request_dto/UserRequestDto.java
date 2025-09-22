package com.dtm.dtmweb.dto.request_dto;

import lombok.Builder;

@Builder
public record UserRequestDto(
        String secret
) {
}
