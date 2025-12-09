package com.gbc.goal.events.kafka;

import com.gbc.goal.events.GoalCompletedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class GoalEventConsumer {

    @KafkaListener(topics = "goal-completed-topic", groupId = "event-service-group")
    public void consume(GoalCompletedEvent event) {

        System.out.println("✅ Received Goal Completion Event:");
        System.out.println("Goal ID: " + event.getGoalId());
        System.out.println("Title: " + event.getTitle());
        System.out.println("User ID: " + event.getUserId());

        // ✅ Here you can recommend relevant wellness events
    }
}
