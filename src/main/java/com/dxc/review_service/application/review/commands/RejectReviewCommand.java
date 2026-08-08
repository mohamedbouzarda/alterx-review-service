package com.dxc.review_service.application.review.commands;

import java.util.UUID;

public record RejectReviewCommand(
        UUID reviewId,
        String outsourcingManagerId,
        String justification
) {}