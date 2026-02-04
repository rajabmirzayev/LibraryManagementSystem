package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.dto.ApiResponse;
import com.library.librarymanagementsystem.dto.reservation.*;
import com.library.librarymanagementsystem.service.ReservationService;
import com.library.librarymanagementsystem.util.enums.ReservationStatus;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservation")
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<@NonNull ApiResponse<CreateReservationResponse>> createReservation(
            @Valid @RequestBody CreateReservationRequest createReservationRequest
    ) {
        var response = reservationService.createReservation(createReservationRequest);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<@NonNull ApiResponse<DeleteReservationResponse>> deleteReservation(
            @PathVariable Long id
    ) {
        var response = reservationService.deleteReservation(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    public ResponseEntity<@NonNull ApiResponse<List<GetReservationResponse>>> getAllReservations() {
        var response = reservationService.getAllReservations();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<@NonNull ApiResponse<GetReservationResponse>> getReservationById(
            @PathVariable Long id
    ) {
        var response = reservationService.getReservationById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<@NonNull ApiResponse<UpdateReservationResponse>> updateReservation(
            @PathVariable Long id,
            @RequestParam ReservationStatus status
    ) {
        var response = reservationService.updateReservationStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
