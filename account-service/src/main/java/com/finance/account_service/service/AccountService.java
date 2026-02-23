package com.finance.account_service.service;

import com.finance.account_service.model.Account;
import com.finance.account_service.model.Transaction;
import com.finance.account_service.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository repository;

    public void applyTransaction(Transaction event) {
        if (event == null || event.getAccountId() == null) {
            return;
        }

        repository.findById(event.getAccountId()).ifPresent(account -> {
            Double currentAmount = account.getAmount() != null ? account.getAmount() : 0.0;
            double delta = calculateDelta(event);

            account.setAmount(currentAmount + delta);
            account.setUpdatedAt(LocalDate.now());
            repository.save(account);
        });
    }

    private double calculateDelta(Transaction event) {
        double amount = event.getAmount();
        String type = event.getType();

        if (type == null) {
            return -amount;
        }

        if ("INCOME".equalsIgnoreCase(type)) {
            return amount;
        }

        // Par défaut, on considère que ce n'est pas un revenu (dépense)
        return -amount;
    }
}