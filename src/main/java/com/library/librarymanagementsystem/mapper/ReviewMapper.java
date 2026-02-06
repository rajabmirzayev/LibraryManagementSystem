package com.library.librarymanagementsystem.mapper;

import com.library.librarymanagementsystem.dto.review.CreateReviewRequest;
import com.library.librarymanagementsystem.dto.review.CreateReviewResponse;
import com.library.librarymanagementsystem.entity.BookEntity;
import com.library.librarymanagementsystem.entity.ReviewEntity;
import com.library.librarymanagementsystem.entity.UserEntity;
import com.library.librarymanagementsystem.exception.BookNotFoundException;
import com.library.librarymanagementsystem.exception.UserNotFoundException;
import com.library.librarymanagementsystem.repository.BookRepository;
import com.library.librarymanagementsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class ReviewMapper {
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public ReviewEntity toReviewEntity(CreateReviewRequest createReviewRequest) {
        BookEntity bookEntity = bookRepository.findById(createReviewRequest.getBookId())
                .orElseThrow(BookNotFoundException::new);

        UserEntity userEntity = userRepository.findById(createReviewRequest.getUserId())
                .orElseThrow(UserNotFoundException::new);

        return ReviewEntity.builder()
                .book(bookEntity)
                .author(userEntity)
                .rating(createReviewRequest.getRating())
                .comment(createReviewRequest.getComment())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    public CreateReviewResponse toCreateReviewResponse(ReviewEntity reviewEntity) {
        return CreateReviewResponse.builder()
                .id(reviewEntity.getId())
                .book(reviewEntity.getBook())
                .author(reviewEntity.getAuthor())
                .rating(reviewEntity.getRating())
                .comment(reviewEntity.getComment())
                .createdAt(reviewEntity.getCreatedAt())
                .updatedAt(reviewEntity.getUpdatedAt())
                .build();
    }
}
