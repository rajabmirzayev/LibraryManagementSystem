package com.library.librarymanagementsystem.entity;

import com.library.librarymanagementsystem.util.enums.Role;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Entity
@Table(name = "user_entity")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String firstName;
    String lastName;
    String username;
    String email;
    String password;
    String phoneNumber;

    @Enumerated(EnumType.STRING)
    Role role;
    int reservationCount;
    LocalDate registrationDate;
    boolean active;
}