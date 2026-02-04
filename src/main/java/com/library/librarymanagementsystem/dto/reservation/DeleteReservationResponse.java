package com.library.librarymanagementsystem.dto.reservation;

import com.library.librarymanagementsystem.entity.BookEntity;
import com.library.librarymanagementsystem.entity.UserEntity;
import com.library.librarymanagementsystem.util.enums.ReservationStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DeleteReservationResponse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    UserEntity user;
    BookEntity book;
    LocalDate reservationDate;
    LocalDate dueDate;
    ReservationStatus reservationStatus;
}
