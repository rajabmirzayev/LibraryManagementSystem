package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.dto.reservation.*;
import com.library.librarymanagementsystem.entity.BookEntity;
import com.library.librarymanagementsystem.entity.ReservationEntity;
import com.library.librarymanagementsystem.entity.UserEntity;
import com.library.librarymanagementsystem.exception.BookIsNotAvailableException;
import com.library.librarymanagementsystem.exception.ReservationNotFoundException;
import com.library.librarymanagementsystem.exception.UserIsNotActiveException;
import com.library.librarymanagementsystem.mapper.ReservationMapper;
import com.library.librarymanagementsystem.repository.ReservationRepository;
import com.library.librarymanagementsystem.util.enums.ReservationStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;
    private final BookService bookService;

    public CreateReservationResponse createReservation(
            CreateReservationRequest createReservationRequest
    ) {
        ReservationEntity reservationEntity = reservationMapper.toReservationEntity(createReservationRequest);

        validateUser(reservationEntity.getUser());
        validateBook(reservationEntity.getBook());

        BookEntity bookEntity = reservationEntity.getBook(); // get reserved book

        reservationEntity.setBook(bookService.reserveBook(bookEntity)); // update reserved book

        reservationRepository.save(reservationEntity); // save reservation

        return reservationMapper.toCreateReservationResponse(reservationEntity);
    }

    public DeleteReservationResponse deleteReservation(
            Long id
    ) {
        ReservationEntity reservation = reservationRepository.findById(id)
                .orElseThrow(ReservationNotFoundException::new);

        reservationRepository.delete(
                reservation
        );

        return reservationMapper.toDeleteReservationResponse(reservation);
    }

    public List<GetReservationResponse> getAllReservations() {
        List<ReservationEntity> reservations = reservationRepository.findAll();

        return reservations.stream()
                .map(reservationMapper::toGetReservationResponse)
                .toList();
    }

    public GetReservationResponse getReservationById(Long id) {
        ReservationEntity reservation = reservationRepository.findById(id)
                .orElseThrow(ReservationNotFoundException::new);

        return reservationMapper.toGetReservationResponse(reservation);
    }

    public UpdateReservationResponse updateReservationStatus(
            Long id,
            ReservationStatus reservationStatus
    ) {
        ReservationEntity reservation = reservationRepository.findById(id)
                .orElseThrow(ReservationNotFoundException::new);

        reservation.setReservationStatus(reservationStatus);
        reservationRepository.save(reservation);

        return reservationMapper.toUpdateReservationResponse(reservation);
    }

    private void validateUser(UserEntity userEntity) {
        if (!userEntity.isActive()) {  // check user is active
            throw new UserIsNotActiveException();
        }
    }

    private void validateBook(BookEntity bookEntity) {
        if (!bookEntity.isAvailable()) { // check book is active
            throw new BookIsNotAvailableException();
        }
    }
}
