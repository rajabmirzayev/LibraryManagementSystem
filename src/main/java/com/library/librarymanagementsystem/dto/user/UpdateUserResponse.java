package com.library.librarymanagementsystem.dto.user;

import com.library.librarymanagementsystem.util.enums.Role;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateUserResponse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String firstName;
    String lastName;
    String username;
    String email;
    String password;
    String phoneNumber;
    Role role;
    int reservationCount;
    LocalDate registrationDate;
    boolean active;
}
