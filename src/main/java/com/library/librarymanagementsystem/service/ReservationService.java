package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.dto.reservation.CreateReservationRequest;
import com.library.librarymanagementsystem.dto.reservation.CreateReservationResponse;
import com.library.librarymanagementsystem.entity.ReservationEntity;
import com.library.librarymanagementsystem.exception.BookIsNotAvailableException;
import com.library.librarymanagementsystem.exception.UserIsNotActiveException;
import com.library.librarymanagementsystem.mapper.ReservationMapper;
import com.library.librarymanagementsystem.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    public CreateReservationResponse createReservation(
            CreateReservationRequest createReservationRequest
    ) {
        ReservationEntity reservationEntity = reservationMapper.toReservationEntity(createReservationRequest);

        if (!reservationEntity.getUser().isActive()) {
            throw new UserIsNotActiveException();
        }

        if (!reservationEntity.getBook().isAvailable()) {
            throw new BookIsNotAvailableException();
        }

        reservationRepository.save(reservationEntity);

        return reservationMapper.toCreateReservationResponse(reservationEntity);
    }
}
