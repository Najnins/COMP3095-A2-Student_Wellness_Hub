package com.gbc.goal.controller;

import com.gbc.goal.events.GoalCompletedEvent;
import com.gbc.goal.model.Goal;
import com.gbc.goal.service.GoalEventPublisher;
import com.gbc.goal.service.GoalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/goals")
public class GoalController {

    private final GoalService goalService;
    private final GoalEventPublisher goalEventPublisher;

    public GoalController(GoalService goalService, GoalEventPublisher goalEventPublisher) {
        this.goalService = goalService;
        this.goalEventPublisher = goalEventPublisher;
    }

    @PostMapping
    public ResponseEntity<Goal> createGoal(@RequestBody Goal goal) {
        return ResponseEntity.ok(goalService.saveGoal(goal));
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<?> completeGoal(@PathVariable String id) {

        Goal goal = goalService.completeGoal(id);

        GoalCompletedEvent event = new GoalCompletedEvent(
                goal.getId(),
                goal.getTitle(),
                goal.getUserId(),
                LocalDateTime.now()
        );

        goalEventPublisher.publishGoalCompleted(event);

        return ResponseEntity.ok("Goal completed & event published");
    }
}
