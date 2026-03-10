package com.forumhub.api.presentation.controller;

import com.forumhub.api.application.service.TopicService;
import com.forumhub.api.presentation.dto.topic.TopicRequestDto;
import com.forumhub.api.presentation.dto.topic.TopicResponseDto;
import com.forumhub.api.presentation.dto.topic.TopicUpdateDto;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/topics")
public class TopicController {

    private final TopicService topicService;

    public TopicController(TopicService topicService) {
        this.topicService = topicService;
    }

    @PostMapping
    public ResponseEntity<TopicResponseDto> createTopic(@RequestBody @Valid TopicRequestDto data,
            @AuthenticationPrincipal UserDetails user,
            UriComponentsBuilder uriBuilder) {
        var response = topicService.createTopic(data, user.getUsername());
        var uri = uriBuilder.path("/topics/{id}").buildAndExpand(response.id()).toUri();
        return ResponseEntity.created(uri).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<TopicResponseDto>> listTopics(
            @PageableDefault(size = 10, sort = { "createdAt" }) Pageable pageable) {
        return ResponseEntity.ok(topicService.getTopics(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicResponseDto> getTopicDetails(@PathVariable Long id) {
        return ResponseEntity.ok(topicService.getTopicById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicResponseDto> updateTopic(@PathVariable Long id,
            @RequestBody @Valid TopicUpdateDto data,
            @AuthenticationPrincipal UserDetails user) {
        return ResponseEntity.ok(topicService.updateTopic(id, data, user.getUsername()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTopic(@PathVariable Long id,
            @AuthenticationPrincipal UserDetails user) {
        topicService.deleteTopic(id, user.getUsername());
        return ResponseEntity.noContent().build();
    }
}
