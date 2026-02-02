package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.entity.ReservationEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservationRepository extends JpaRepository<@NonNull ReservationEntity,@NonNull Long> {
}
