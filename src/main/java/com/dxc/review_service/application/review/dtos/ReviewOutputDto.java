package com.dxc.review_service.application.review.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

public record ReviewOutputDto(
        UUID id, UUID changeId, String outsourcingManagerId,
        String decision, String justification,
        LocalDateTime createdAt, LocalDateTime decidedAt
) {}