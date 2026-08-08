package com.dxc.review_service.application.review.handlers;

import com.dxc.review_service.application.review.commands.CreateReviewCommand;
import com.dxc.review_service.domain.review.entities.Review;
import com.dxc.review_service.domain.review.gateways.IReviewRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateReviewHandler {

    private final IReviewRepository reviewRepository;

    @Transactional
    public void handle(CreateReviewCommand command) {
        reviewRepository.findByChangeId(command.changeId()).ifPresent(r -> {
            throw new IllegalStateException("Review déjà créée pour changeId: " + command.changeId());
        });
        Review review = Review.create(command.changeId());
        reviewRepository.save(review);
        log.info("Review créée pour changeId: {}", command.changeId());
    }
}