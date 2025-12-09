package com.gbc.goal.service;

import com.gbc.goal.events.GoalCompletedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class GoalEventPublisher {

    private final KafkaTemplate<String, GoalCompletedEvent> kafkaTemplate;

    public GoalEventPublisher(KafkaTemplate<String, GoalCompletedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishGoalCompleted(GoalCompletedEvent event) {
        kafkaTemplate.send("goal.completed.topic", event);
    }
}
