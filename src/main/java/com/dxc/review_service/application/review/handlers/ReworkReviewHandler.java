package com.dxc.review_service.application.review.handlers;

import com.dxc.review_service.application.review.commands.ReworkReviewCommand;
import com.dxc.review_service.application.review.services.ChangeOwnershipVerifier;
import com.dxc.review_service.domain.review.entities.Review;
import com.dxc.review_service.domain.review.events.OutsourcingDecisionRecordedEvent;
import com.dxc.review_service.domain.review.gateways.IReviewEventPublisher;
import com.dxc.review_service.domain.review.gateways.IReviewRepository;
import com.dxc.review_service.domain.review.valueobjects.Justification;
import com.dxc.review_service.shared.exceptions.ReviewNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReworkReviewHandler {

    private final IReviewRepository reviewRepository;
    private final IReviewEventPublisher eventPublisher;
    private final ChangeOwnershipVerifier ownershipVerifier;

    @Transactional
    public void handle(ReworkReviewCommand command, String companyId) {

        Review review = reviewRepository.findById(command.reviewId())
                .orElseThrow(() -> new ReviewNotFoundException(
                        "Review non trouvée: " + command.reviewId()));

        ownershipVerifier.verifyOwnership(review.getChangeId(), companyId);

        review.requestRework(
                command.outsourcingManagerId(),
                Justification.of(command.justification()));

        reviewRepository.save(review);

        review.pullDomainEvents().forEach(event -> {
            if (event instanceof OutsourcingDecisionRecordedEvent e) {
                eventPublisher.publishDecision(e);
            }
        });

        log.info("Rework demandé pour: {}", review.getChangeId());
    }
}