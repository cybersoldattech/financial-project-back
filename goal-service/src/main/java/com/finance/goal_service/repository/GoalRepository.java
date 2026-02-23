package com.finance.goal_service.repository;

import com.finance.goal_service.model.Goal;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface GoalRepository extends MongoRepository<Goal, String> {

    List<Goal> findByUserId(String userId);
}

