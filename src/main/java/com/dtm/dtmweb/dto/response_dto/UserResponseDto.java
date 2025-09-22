package com.dtm.dtmweb.dto.response_dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record UserResponseDto(
        String uuid,
        @JsonProperty("major1_subject_id") String major1Name,
        @JsonProperty("major2_subject_id") String major2Name,
        @JsonProperty("major2_subject_id") Boolean hasAttempted
) {
}
