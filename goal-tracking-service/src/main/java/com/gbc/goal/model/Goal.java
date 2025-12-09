package com.gbc.goal.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.io.Serializable;

@Document(collection = "goals")
public class Goal implements Serializable {

    @Id
    private String id;

    private String title;
    private String description;
    private String status;
    private String category;
    private String targetDate;
    private String userId;

    public Goal() {}

    public Goal(String title, String description, String status, String category, String targetDate) {
        this.title = title;
        this.description = description;
        this.status = status;
        this.category = category;
        this.targetDate = targetDate;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getTargetDate() { return targetDate; }
    public void setTargetDate(String targetDate) { this.targetDate = targetDate; }
}
