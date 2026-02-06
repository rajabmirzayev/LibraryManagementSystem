package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.entity.ReviewEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<@NonNull ReviewEntity,@NonNull Long> {
}
