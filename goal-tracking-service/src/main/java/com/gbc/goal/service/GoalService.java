package com.gbc.goal.service;
import com.gbc.goal.model.Goal;
import com.gbc.goal.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import com.gbc.goal.events.GoalCompletedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import com.gbc.goal.client.WellnessClient;


import java.util.List;

@Service
public class GoalService {

    private final GoalRepository goalRepository;

    public GoalService(GoalRepository goalRepository) {
        this.goalRepository = goalRepository;
    }

    // ✅ Get all goals (cached)
    @Cacheable(value = "goals")
    public List<Goal> getAllGoals() {
        System.out.println("⏳ Loading goals from MongoDB...");
        return goalRepository.findAll();
    }

    // ✅ Get goal by ID (individually cached)
    @Cacheable(value = "goal", key = "#id")
    public Goal getGoalById(String id) {
        System.out.println("⏳ Loading goal from MongoDB... ID=" + id);
        return goalRepository.findById(id).orElse(null);
    }

    // ✅ Save or update goal
    @Caching(
            put = { @CachePut(value = "goal", key = "#result.id") },
            evict = { @CacheEvict(value = "goals", allEntries = true) }
    )
    public Goal saveGoal(Goal goal) {
        System.out.println("💾 Saving goal to MongoDB + updating Redis cache...");
        return goalRepository.save(goal);
    }

    // ✅ Delete a goal (remove single + list caches)
    @Caching(
            evict = {
                    @CacheEvict(value = "goal", key = "#id"),
                    @CacheEvict(value = "goals", allEntries = true)
            }
    )
    public Goal completeGoal(String id) {
        Goal goal = goalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Goal not found"));

        goal.setStatus("completed");

        return goalRepository.save(goal);
    }


    public void deleteGoal(String id) {
        System.out.println("🗑 Deleting goal + clearing caches... ID=" + id);
        goalRepository.deleteById(id);
    }

    @Autowired
    private WellnessClient wellnessClient;

    @com.gbc.goal.service.CircuitBreaker(name = "wellnessService", fallbackMethod = "fallbackResources")
    public List<String> getSuggestedResources(String category) {
        return wellnessClient.getResourcesByCategory(category);
    }

    // ✅ Fallback Method
    public List<String> fallbackResources(String category, Throwable ex) {
        return List.of(
                "Default Wellness Tip: Stay hydrated",
                "Default Wellness Tip: Take short breaks"
        );
    }
    //  Manually clear all caches
    @Caching(
            evict = {
                    @CacheEvict(value = "goal", allEntries = true),
                    @CacheEvict(value = "goals", allEntries = true)
            }
    )
    public void clearCache() {
        System.out.println("🧹 All Goal caches cleared manually.");
    }
}
