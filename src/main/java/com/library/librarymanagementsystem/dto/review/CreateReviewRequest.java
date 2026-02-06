package com.library.librarymanagementsystem.dto.review;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateReviewRequest {
    @NotNull(message = "Book Id must not be null")
    Long bookId;

    @NotNull(message = "User Id must not be null")
    Long userId;

    @NotNull(message = "Rating must not be null")
    @Min(value = 1, message = "Rating must be minimum 1")
    @Max(value = 5, message = "Rating must be maximum 5")
    Integer rating;

    @Size(max = 200, message = "Comment must be maximum 200 characters")
    String comment;
}
