package com.finance.goal_service.controller;

import com.finance.goal_service.dto.GoalProgressResponse;
import com.finance.goal_service.model.Goal;
import com.finance.goal_service.service.GoalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/goals")
@RequiredArgsConstructor
public class GoalController {

    private final GoalService service;

    @PostMapping
    public ResponseEntity<Goal> create(@RequestBody Goal goal) {
        Goal saved = service.create(goal);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/user/{userId}")
    public List<Goal> findByUser(@PathVariable String userId) {
        return service.findByUser(userId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Goal> findById(@PathVariable String id) {
        Goal goal = service.findById(id);
        if (goal == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(goal);
    }

    @GetMapping("/{id}/progress")
    public ResponseEntity<GoalProgressResponse> getProgress(@PathVariable String id) {
        GoalProgressResponse progress = service.getProgress(id);
        if (progress == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(progress);
    }
}

