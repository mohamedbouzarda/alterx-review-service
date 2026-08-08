package com.dxc.review_service.domain.review.gateways;

import com.dxc.review_service.domain.review.entities.Review;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IReviewRepository {
    Review save(Review review);
    Optional<Review> findById(UUID id);
    Optional<Review> findByChangeId(UUID changeId);
    List<Review> findByChangeIdIn(List<UUID> changeIds);
}