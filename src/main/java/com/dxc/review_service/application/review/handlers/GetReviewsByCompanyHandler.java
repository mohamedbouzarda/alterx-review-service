package com.dxc.review_service.application.review.handlers;

import com.dxc.review_service.application.review.dtos.ReviewOutputDto;
import com.dxc.review_service.domain.review.entities.Review;
import com.dxc.review_service.domain.review.gateways.IChangeServiceClient;
import com.dxc.review_service.domain.review.gateways.IReviewRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class GetReviewsByCompanyHandler {

    private final IReviewRepository reviewRepository;
    private final IChangeServiceClient changeServiceClient;

    public List<ReviewOutputDto> handle(String companyId) {
        var changeIds = changeServiceClient.getChangeIdsByCompany(companyId);
        if (changeIds.isEmpty()) return List.of();

        return reviewRepository.findByChangeIdIn(changeIds)
                .stream().map(this::toDto).toList();
    }

    private ReviewOutputDto toDto(Review r) {
        return new ReviewOutputDto(
                r.getId(), r.getChangeId(), r.getOutsourcingManagerId(),
                r.getDecision().name(),
                r.getJustification() != null ? r.getJustification().value() : null,
                r.getCreatedAt(), r.getDecidedAt());
    }
}