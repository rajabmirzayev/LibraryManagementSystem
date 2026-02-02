package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.entity.ReservationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<ReservationEntity,Long> {
}
