package com.finance.user_service.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "users")
public class User {

    @Id
    private String id;

    private String firstName;
    private String lastName;
    private String libelle;
    private LocalDate birthdayDate;
    private String tel;
    private String adresse;
    private String country;
    private String ip;
    private String password;

    private LocalDate createdAt;
    private LocalDate updatedAt;
    private LocalDate deletedAt;
}