package com.dxc.review_service.infrastructure.persistence;

import com.dxc.review_service.domain.review.entities.Review;
import com.dxc.review_service.domain.review.gateways.IReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class ReviewRepositoryAdapter implements IReviewRepository {

    private final JpaReviewRepository jpaRepository;
    private final ReviewMapper mapper;

    @Override
    public Review save(Review review) {
        return mapper.toDomain(jpaRepository.save(mapper.toJpa(review)));
    }

    @Override
    public Optional<Review> findById(UUID id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Review> findByChangeId(UUID changeId) {
        return jpaRepository.findByChangeId(changeId).map(mapper::toDomain);
    }

    @Override
    public List<Review> findByChangeIdIn(List<UUID> changeIds) {
        return jpaRepository.findByChangeIdIn(changeIds)
                .stream().map(mapper::toDomain).toList();
    }
}