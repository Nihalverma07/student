package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.Topic;
import java.util.List;

public interface TopicService {
    void addTopic(Topic topic);
    Topic getTopicById(String id);
    List<Topic> getAllTopics();
    void updateTopic(String id, Topic topic);
    void deleteTopic(String id);
}
