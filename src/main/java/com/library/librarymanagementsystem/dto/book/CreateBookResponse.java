package com.library.librarymanagementsystem.dto.book;

import com.library.librarymanagementsystem.util.enums.Genre;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateBookResponse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String title;
    String author;
    Integer publicationYear;
    Genre genre;
    boolean available;
    String description;
    Integer stock;
    Integer pages;
}
