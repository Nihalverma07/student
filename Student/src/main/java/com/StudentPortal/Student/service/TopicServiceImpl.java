package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.Topic;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class TopicServiceImpl implements TopicService {
    private final Map<String, Topic> topics = new HashMap<>();

    @Override
    public void addTopic(Topic topic) {
        topics.put(topic.getId(), topic);
    }

    @Override
    public Topic getTopicById(String id) {
        return topics.get(id);
    }

    @Override
    public List<Topic> getAllTopics() {
        return new ArrayList<>(topics.values());
    }

    @Override
    public void updateTopic(String id, Topic topic) {
        topics.put(id, topic);
    }

    @Override
    public void deleteTopic(String id) {
        topics.remove(id);
    }
}
