package com.library.librarymanagementsystem.mapper;

import com.library.librarymanagementsystem.dto.reservation.*;
import com.library.librarymanagementsystem.entity.BookEntity;
import com.library.librarymanagementsystem.entity.ReservationEntity;
import com.library.librarymanagementsystem.entity.UserEntity;
import com.library.librarymanagementsystem.exception.BookNotFoundException;
import com.library.librarymanagementsystem.exception.UserNotFoundException;
import com.library.librarymanagementsystem.repository.BookRepository;
import com.library.librarymanagementsystem.repository.UserRepository;
import com.library.librarymanagementsystem.util.enums.ReservationStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ReservationMapper {
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public ReservationEntity toReservationEntity(
            CreateReservationRequest createReservationRequest
    ) {
        UserEntity user = userRepository.findById(createReservationRequest.getUserId())
                .orElseThrow(UserNotFoundException::new);

        BookEntity book = bookRepository.findById(createReservationRequest.getBookId())
                .orElseThrow(BookNotFoundException::new);

        return ReservationEntity.builder()
                .user(user)
                .book(book)
                .reservationDate(createReservationRequest.getReservationDate())
                .dueDate(createReservationRequest.getReservationDate().plusMonths(1))
                .reservationStatus(ReservationStatus.PENDING)
                .build();
    }

    public CreateReservationResponse toCreateReservationResponse(
            ReservationEntity reservationEntity
    ) {
        return CreateReservationResponse.builder()
                .id(reservationEntity.getId())
                .user(reservationEntity.getUser())
                .book(reservationEntity.getBook())
                .reservationDate(reservationEntity.getReservationDate())
                .dueDate(reservationEntity.getReservationDate().plusMonths(1))
                .reservationStatus(reservationEntity.getReservationStatus())
                .build();
    }

    public DeleteReservationResponse toDeleteReservationResponse(
            ReservationEntity reservationEntity
    ) {
        return DeleteReservationResponse.builder()
                .id(reservationEntity.getId())
                .user(reservationEntity.getUser())
                .book(reservationEntity.getBook())
                .reservationDate(reservationEntity.getReservationDate())
                .dueDate(reservationEntity.getReservationDate().plusMonths(1))
                .reservationStatus(reservationEntity.getReservationStatus())
                .build();
    }

    public GetReservationResponse toGetReservationResponse(
            ReservationEntity reservationEntity
    ) {
        return GetReservationResponse.builder()
                .id(reservationEntity.getId())
                .user(reservationEntity.getUser())
                .book(reservationEntity.getBook())
                .reservationDate(reservationEntity.getReservationDate())
                .dueDate(reservationEntity.getReservationDate().plusMonths(1))
                .reservationStatus(reservationEntity.getReservationStatus())
                .build();
    }

    public UpdateReservationResponse toUpdateReservationResponse(
            ReservationEntity reservationEntity
    ) {
        return UpdateReservationResponse.builder()
                .id(reservationEntity.getId())
                .user(reservationEntity.getUser())
                .book(reservationEntity.getBook())
                .reservationDate(reservationEntity.getReservationDate())
                .dueDate(reservationEntity.getReservationDate().plusMonths(1))
                .reservationStatus(reservationEntity.getReservationStatus())
                .build();
    }
}
