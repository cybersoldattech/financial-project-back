package com.finance.transaction_service.service;

import com.finance.transaction_service.event.TransactionEventPublisher;
import com.finance.transaction_service.model.Transaction;
import com.finance.transaction_service.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository repository;
    private final TransactionEventPublisher publisher;

    public Transaction create(Transaction transaction) {

        LocalDate now = LocalDate.now();

        if (transaction.getCreatedAt() == null) {
            transaction.setCreatedAt(now);
        }
        transaction.setUpdatedAt(now);

        Transaction saved = repository.save(transaction);

        publisher.publishTransactionCreated(saved);

        return saved;
    }
}