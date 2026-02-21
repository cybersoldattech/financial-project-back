package com.finance.transaction_service.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "transactions")
public class Transaction {

    @Id
    private String id;

    private String userId;
    private String accountId;
    private String categoryId;
    private String goalId;
    private String libelle;
    private String description;
    private double amount;
    private String type; // INCOME ou EXPENSE
    private String priorityType; // ESSENTIAL ou NON_ESSENTIAL
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private LocalDate deletedAt;
}