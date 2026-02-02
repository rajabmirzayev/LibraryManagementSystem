package com.library.librarymanagementsystem.dto.book;

import com.library.librarymanagementsystem.util.enums.Genre;
import lombok.*;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateBookResponse {
    Long id;
    String title;
    String author;
    Integer publicationYear;
    Genre genre;
    boolean available;
    String description;
}
