package com.dxc.review_service.application.review.commands;

import java.util.UUID;

public record ApproveReviewCommand(
        UUID reviewId,
        String outsourcingManagerId,
        String justification
) {}