package com.dxc.review_service.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface JpaReviewRepository extends JpaRepository<ReviewJpaEntity, UUID> {
    Optional<ReviewJpaEntity> findByChangeId(UUID changeId);
    List<ReviewJpaEntity> findByChangeIdIn(List<UUID> changeIds);
}