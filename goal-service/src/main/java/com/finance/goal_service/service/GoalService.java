package com.finance.goal_service.service;

import com.finance.goal_service.dto.GoalProgressResponse;
import com.finance.goal_service.model.Goal;
import com.finance.goal_service.repository.GoalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GoalService {

    private final GoalRepository repository;
    private final RestTemplate restTemplate;

    private static final String ACCOUNT_SERVICE_BASE_URL = "http://localhost:8082/accounts";

    public Goal create(Goal goal) {
        LocalDate now = LocalDate.now();
        goal.setCreatedAt(now);
        goal.setUpdatedAt(now);
        return repository.save(goal);
    }

    public List<Goal> findByUser(String userId) {
        return repository.findByUserId(userId);
    }

    public Goal findById(String id) {
        return repository.findById(id).orElse(null);
    }

    public GoalProgressResponse getProgress(String goalId) {
        Goal goal = findById(goalId);
        if (goal == null) {
            return null;
        }

        double totalAmount = 0.0;

        if (goal.getAccountIds() != null) {
            for (String accountId : goal.getAccountIds()) {
                if (accountId == null || accountId.isBlank()) {
                    continue;
                }
                try {
                    AccountDto account = restTemplate.getForObject(
                            ACCOUNT_SERVICE_BASE_URL + "/" + accountId,
                            AccountDto.class
                    );
                    if (account != null && account.amount() != null) {
                        totalAmount += account.amount();
                    }
                } catch (Exception ignored) {
                    // Si un compte n'est pas disponible, on l'ignore simplement pour le calcul
                }
            }
        }

        double budget = goal.getBudget();
        double progress = budget > 0 ? (totalAmount / budget) * 100.0 : 0.0;
        if (progress > 100.0) {
            progress = 100.0;
        }

        return GoalProgressResponse.builder()
                .goalId(goal.getId())
                .libelle(goal.getLibelle())
                .budget(budget)
                .currentAmount(totalAmount)
                .progressPercentage(progress)
                .build();
    }

    /**
     * Projection minimale d'un compte récupéré depuis account-service.
     */
    private record AccountDto(String id, String userId, String libelle, Double amount) {
    }
}

