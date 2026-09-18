package com.voshify.ordering.application;

import com.voshify.ordering.database.posgress.entity.Review;
import com.voshify.ordering.database.posgress.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReviewApplicationServiceImpl implements ReviewApplicationService {
    private final ReviewRepository reviewRepository;

    @Override
    public ReviewInfo getReview(Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + reviewId));

        return new ReviewInfo(
                review.getId(),
                review.getOrder() != null ? review.getOrder().getId() : null,
                review.getUserId(),
                review.getStoreId(),
                review.getRating(),
                review.getComment()
        );
    }
}
