package com.library.librarymanagementsystem.dto.book;

import com.library.librarymanagementsystem.util.enums.Genre;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateBookRequest {
    @NotBlank(message = "Title must not be blank")
    @Size(min = 1, max = 70, message = "Title must be between 1 and 70 characters")
    String title;

    @NotBlank(message = "Author must not be blank")
    @Size(min = 3, max = 30, message = "Author must be between 3 and 30 characters")
    String author;

    @NotNull(message = "Publication Year must not be null")
    @Min(value = 1450, message = "Publication year must be no earlier than 1450")
    @Max(value = 2100, message = "Publication year must be earlier than 2100")
    Integer publicationYear;

    @NotNull(message = "Genre must not be null")
    Genre genre;

    @NotNull
    Boolean available;

    @Size(max = 300, message = "Description must be between 0 and 300 characters")
    String description;

    @Min(value = 0, message = "Stock must be minimum 0")
    @NotNull(message = "Stock must not be null")
    Integer stock;

    @Min(value = 0, message = "Pages must be minimum 0")
    @NotNull(message = "Pages must not be null")
    Integer pages;
}
