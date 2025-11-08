package com.gbc.goal.controller;

import com.gbc.goal.model.Goal;
import com.gbc.goal.service.GoalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/goals")
public class GoalController {

    private final GoalService goalService;

    public GoalController(GoalService goalService) {
        this.goalService = goalService;
    }

    // ✅ Get all goals (cached list)
    @GetMapping
    public ResponseEntity<List<Goal>> getAllGoals() {
        List<Goal> goals = goalService.getAllGoals();
        return ResponseEntity.ok(goals);
    }

    // ✅ Get goal by ID (cached single record)
    @GetMapping("/{id}")
    public ResponseEntity<Goal> getGoalById(@PathVariable String id) {
        Goal goal = goalService.getGoalById(id);
        return (goal != null) ? ResponseEntity.ok(goal) : ResponseEntity.notFound().build();
    }

    // ✅ Get goals by category (optional extension)
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Goal>> getGoalsByCategory(@PathVariable String category) {
        List<Goal> all = goalService.getAllGoals();
        List<Goal> filtered = all.stream()
                .filter(g -> g.getCategory() != null && g.getCategory().equalsIgnoreCase(category))
                .toList();
        return ResponseEntity.ok(filtered);
    }

    // ✅ Get goals by status (optional extension)
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Goal>> getGoalsByStatus(@PathVariable String status) {
        List<Goal> all = goalService.getAllGoals();
        List<Goal> filtered = all.stream()
                .filter(g -> g.getStatus() != null && g.getStatus().equalsIgnoreCase(status))
                .toList();
        return ResponseEntity.ok(filtered);
    }

    // ✅ Create new goal (save + cache)
    @PostMapping
    public ResponseEntity<Goal> createGoal(@RequestBody Goal goal) {
        Goal savedGoal = goalService.saveGoal(goal);
        return ResponseEntity.ok(savedGoal);
    }

    // ✅ Update goal (update DB + cache)
    @PutMapping("/{id}")
    public ResponseEntity<Goal> updateGoal(@PathVariable String id, @RequestBody Goal goalDetails) {
        goalDetails.setId(id);
        Goal updatedGoal = goalService.saveGoal(goalDetails);
        return ResponseEntity.ok(updatedGoal);
    }

    // ✅ Delete goal (remove from DB + cache)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGoal(@PathVariable String id) {
        goalService.deleteGoal(id);
        return ResponseEntity.noContent().build();
    }

    // ✅ Clear cache manually (useful for testing)
    @DeleteMapping("/cache/clear")
    public ResponseEntity<String> clearCache() {
        goalService.clearCache();
        return ResponseEntity.ok("All goal caches cleared successfully.");
    }
}
