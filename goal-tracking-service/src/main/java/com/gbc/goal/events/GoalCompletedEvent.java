package com.gbc.goal.events;

import java.time.LocalDateTime;

public class GoalCompletedEvent {

    private String goalId;
    private String title;
    private String userId;
    private LocalDateTime completedAt;

    // ✅ REQUIRED no-args constructor for Kafka JSON serialization
    public GoalCompletedEvent() {}

    // ✅ REQUIRED constructor that your controller is calling
    public GoalCompletedEvent(String goalId, String title, String userId, LocalDateTime completedAt) {
        this.goalId = goalId;
        this.title = title;
        this.userId = userId;
        this.completedAt = completedAt;
    }

    // ✅ Getters & Setters
    public String getGoalId() {
        return goalId;
    }

    public void setGoalId(String goalId) {
        this.goalId = goalId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }
}
