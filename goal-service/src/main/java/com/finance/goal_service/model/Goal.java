package com.finance.goal_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "goals")
public class Goal {

    @Id
    private String id;

    private String userId;
    private String libelle;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private double budget;

    private List<String> accountIds;

    private LocalDate createdAt;
    private LocalDate updatedAt;
}

