package com.library.librarymanagementsystem.entity;

import com.library.librarymanagementsystem.util.enums.Genre;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "book_entity")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String title;
    String author;
    Integer publicationYear;
    Genre genre;
    boolean available;
    String description;
    int stock;
    Integer pages;
}
