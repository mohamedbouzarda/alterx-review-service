package com.dxc.review_service.infrastructure.messaging;

import com.dxc.review_service.application.review.commands.CreateReviewCommand;
import com.dxc.review_service.application.review.handlers.CreateReviewHandler;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class ChangeSubmittedToReviewListener {

    private final CreateReviewHandler createReviewHandler;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "change.review-requests.v1", groupId = "review-service-group")
    public void onChangeSubmittedToReview(String rawPayload) {
        try {
            MinimalReviewRequestPayload payload =
                    objectMapper.readValue(rawPayload, MinimalReviewRequestPayload.class);
            log.info("Review request reçue pour changeId: {}", payload.changeId());
            createReviewHandler.handle(new CreateReviewCommand(payload.changeId()));
        } catch (Exception e) {
            log.error("Erreur review-requests: {}", e.getMessage());
        }
    }

    public record MinimalReviewRequestPayload(
            @JsonProperty("eventId") UUID eventId,
            @JsonProperty("changeId") UUID changeId,
            @JsonProperty("occurredOn") String occurredOn
    ) {}
}