package com.forumhub.api.application.service;

import com.forumhub.api.domain.course.CourseRepository;
import com.forumhub.api.domain.exception.DomainException;
import com.forumhub.api.domain.exception.NotFoundException;
import com.forumhub.api.domain.topic.Topic;
import com.forumhub.api.domain.topic.TopicRepository;
import com.forumhub.api.domain.user.UserRepository;
import com.forumhub.api.presentation.dto.topic.TopicRequestDto;
import com.forumhub.api.presentation.dto.topic.TopicResponseDto;
import com.forumhub.api.presentation.dto.topic.TopicUpdateDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TopicService {

    private final TopicRepository topicRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public TopicService(TopicRepository topicRepository, UserRepository userRepository,
            CourseRepository courseRepository) {
        this.topicRepository = topicRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    public TopicResponseDto createTopic(TopicRequestDto data, String authorEmail) {
        var user = userRepository.findByEmail(authorEmail);
        if (user == null) {
            throw new NotFoundException("Author not found");
        }

        var course = courseRepository.findByName(data.courseName());
        if (course == null) {
            throw new NotFoundException("Course not found");
        }

        var topic = new Topic(data.title(), data.message(), (com.forumhub.api.domain.user.User) user, course);
        topicRepository.save(topic);

        return new TopicResponseDto(topic);
    }

    public Page<TopicResponseDto> getTopics(Pageable pageable) {
        return topicRepository.findAll(pageable).map(TopicResponseDto::new);
    }

    public TopicResponseDto getTopicById(Long id) {
        var topic = topicRepository.findById(id).orElseThrow(() -> new NotFoundException("Topic not found"));
        return new TopicResponseDto(topic);
    }

    @Transactional
    public TopicResponseDto updateTopic(Long id, TopicUpdateDto data, String userEmail) {
        var topic = topicRepository.findById(id).orElseThrow(() -> new NotFoundException("Topic not found"));

        if (!topic.getAuthor().getEmail().equals(userEmail)) {
            throw new DomainException("Only the author can update this topic");
        }

        topic.updateInfo(data.title(), data.message());
        return new TopicResponseDto(topic);
    }

    @Transactional
    public void deleteTopic(Long id, String userEmail) {
        var topic = topicRepository.findById(id).orElseThrow(() -> new NotFoundException("Topic not found"));

        if (!topic.getAuthor().getEmail().equals(userEmail)) {
            throw new DomainException("Only the author can delete this topic");
        }

        topicRepository.delete(topic);
    }
}
