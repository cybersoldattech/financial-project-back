package com.finance.goal_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GoalProgressResponse {

    private String goalId;
    private String libelle;
    private double budget;
    private double currentAmount;
    private double progressPercentage;
}

