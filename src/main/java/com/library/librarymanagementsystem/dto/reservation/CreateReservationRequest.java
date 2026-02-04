package com.library.librarymanagementsystem.dto.reservation;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateReservationRequest {
    @NotNull(message = "User Id must not be null")
    Long userId;

    @NotNull(message = "Book Id must not be null")
    Long bookId;

    @Future(message = "Reservation date must be in the future")
    @JsonFormat(pattern = "dd-MM-yyyy")
    @NotNull(message = "Reservation date must not be null")
    LocalDate reservationDate;
}
