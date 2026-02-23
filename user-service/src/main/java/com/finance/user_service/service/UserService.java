package com.finance.user_service.service;

import com.finance.user_service.model.User;
import com.finance.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    public User create(User user) {
        LocalDate now = LocalDate.now();
        user.setCreatedAt(now);
        user.setUpdatedAt(now);
        return repository.save(user);
    }

    public List<User> findAll() {
        return repository.findAll();
    }

    public User findById(String id) {
        return repository.findById(id).orElse(null);
    }

    public User update(String id, User updated) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setFirstName(updated.getFirstName());
                    existing.setLastName(updated.getLastName());
                    existing.setLibelle(updated.getLibelle());
                    existing.setBirthdayDate(updated.getBirthdayDate());
                    existing.setTel(updated.getTel());
                    existing.setAdresse(updated.getAdresse());
                    existing.setCountry(updated.getCountry());
                    existing.setIp(updated.getIp());
                    existing.setPassword(updated.getPassword());
                    existing.setUpdatedAt(LocalDate.now());
                    return repository.save(existing);
                })
                .orElse(null);
    }

    public void softDelete(String id) {
        repository.findById(id).ifPresent(user -> {
            user.setDeletedAt(LocalDate.now());
            repository.save(user);
        });
    }
}