package com.forumhub.api.presentation.dto.topic;

import com.forumhub.api.domain.topic.Topic;
import java.time.LocalDateTime;

public record TopicResponseDto(
        Long id,
        String title,
        String message,
        LocalDateTime createdAt,
        String status,
        String authorName,
        String courseName) {
    public TopicResponseDto(Topic topic) {
        this(
                topic.getId(),
                topic.getTitle(),
                topic.getMessage(),
                topic.getCreatedAt(),
                topic.getStatus().toString(),
                topic.getAuthor().getName(),
                topic.getCourse().getName());
    }
}
