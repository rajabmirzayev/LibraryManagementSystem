package com.library.librarymanagementsystem.dto.review;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.library.librarymanagementsystem.entity.BookEntity;
import com.library.librarymanagementsystem.entity.UserEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateReviewResponse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    BookEntity book;
    UserEntity author;
    Integer rating;
    String comment;

    @JsonFormat(pattern = "dd-MM-yyyy")
    LocalDateTime createdAt;

    @JsonFormat(pattern = "dd-MM-yyyy")
    LocalDateTime updatedAt;
}
