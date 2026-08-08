package com.dxc.review_service.application.review.commands;

import java.util.UUID;

public record CreateReviewCommand(UUID changeId) {}