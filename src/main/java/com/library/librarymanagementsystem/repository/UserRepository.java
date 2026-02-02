package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.entity.UserEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<@NonNull UserEntity, @NonNull Long> {
}
