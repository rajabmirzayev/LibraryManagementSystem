package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.dto.review.CreateReviewRequest;
import com.library.librarymanagementsystem.dto.review.CreateReviewResponse;
import com.library.librarymanagementsystem.entity.ReviewEntity;
import com.library.librarymanagementsystem.mapper.ReviewMapper;
import com.library.librarymanagementsystem.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final ReviewMapper reviewMapper;

    public CreateReviewResponse createReview(
            CreateReviewRequest request
    ) {
        ReviewEntity reviewEntity = reviewMapper.toReviewEntity(request);

        reviewRepository.save(reviewEntity);

        return reviewMapper.toCreateReviewResponse(reviewEntity);
    }
}
