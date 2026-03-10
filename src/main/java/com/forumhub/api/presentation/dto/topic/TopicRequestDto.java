package com.forumhub.api.presentation.dto.topic;

import jakarta.validation.constraints.NotBlank;

public record TopicRequestDto(
        @NotBlank String title,
        @NotBlank String message,
        @NotBlank String courseName) {
}
