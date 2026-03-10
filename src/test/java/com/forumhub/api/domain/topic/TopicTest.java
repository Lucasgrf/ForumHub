package com.forumhub.api.domain.topic;

import com.forumhub.api.domain.course.Course;
import com.forumhub.api.domain.user.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TopicTest {

    @Test
    void shouldUpdateInfoWhenDataIsValid() {
        Topic topic = new Topic("Old Title", "Old Message", new User(), new Course());
        topic.updateInfo("New Title", "New Message");

        assertEquals("New Title", topic.getTitle());
        assertEquals("New Message", topic.getMessage());
    }

    @Test
    void shouldNotUpdateInfoWhenDataIsBlankOrNull() {
        Topic topic = new Topic("Old Title", "Old Message", new User(), new Course());
        topic.updateInfo("", null);

        assertEquals("Old Title", topic.getTitle());
        assertEquals("Old Message", topic.getMessage());
    }
}
