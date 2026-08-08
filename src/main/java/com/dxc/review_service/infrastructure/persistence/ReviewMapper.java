package com.dxc.review_service.infrastructure.persistence;

import com.dxc.review_service.domain.review.entities.Review;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapper {

    public ReviewJpaEntity toJpa(Review domain) {
        return ReviewJpaEntity.builder()
                .id(domain.getId())
                .changeId(domain.getChangeId())
                .outsourcingManagerId(domain.getOutsourcingManagerId())
                .decision(domain.getDecision())
                .justificationText(domain.getJustification() != null
                        ? domain.getJustification().value() : null)
                .createdAt(domain.getCreatedAt())
                .decidedAt(domain.getDecidedAt())
                .build();
    }

    public Review toDomain(ReviewJpaEntity jpa) {
        return Review.reconstitue(
                jpa.getId(), jpa.getChangeId(), jpa.getOutsourcingManagerId(),
                jpa.getDecision(), jpa.getJustificationText(),
                jpa.getCreatedAt(), jpa.getDecidedAt());
    }
}