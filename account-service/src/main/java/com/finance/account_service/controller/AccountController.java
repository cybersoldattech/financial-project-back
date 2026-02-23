package com.finance.account_service.controller;

import com.finance.account_service.model.Account;
import com.finance.account_service.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountRepository repository;

    @PostMapping
    public ResponseEntity<Account> create(@RequestBody Account account) {
        Account saved = repository.save(account);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> getById(@PathVariable String id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public List<Account> getByUser(@PathVariable String userId) {
        return repository.findAll()
                .stream()
                .filter(a -> userId.equals(a.getUserId()))
                .toList();
    }
}
