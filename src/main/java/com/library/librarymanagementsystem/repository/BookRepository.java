package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.entity.BookEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<@NonNull BookEntity, @NonNull Integer> {
}
