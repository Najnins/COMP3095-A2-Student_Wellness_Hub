package com.gbc.goal.repository;

import com.gbc.goal.model.Goal;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GoalRepository extends MongoRepository<Goal, String> {
    List<Goal> findByCategory(String category);
    List<Goal> findByStatus(String status);
}
