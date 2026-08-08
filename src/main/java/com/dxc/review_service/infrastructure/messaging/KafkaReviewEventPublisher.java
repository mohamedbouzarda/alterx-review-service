package com.dxc.review_service.infrastructure.messaging;

import com.dxc.review_service.domain.review.events.OutsourcingDecisionRecordedEvent;
import com.dxc.review_service.domain.review.gateways.IReviewEventPublisher;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaReviewEventPublisher implements IReviewEventPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    @Override
    public void publishDecision(OutsourcingDecisionRecordedEvent event) {
        try {
            String payload = objectMapper.writeValueAsString(event);
            kafkaTemplate.send(
                    "review.outsourcing-decision-recorded.v1",   // ← vrai nom confirmé
                    event.changeId(),
                    payload
            );
            log.info("review.outsourcing-decision-recorded.v1 — {}: {}",
                    event.changeId(), event.decision());
        } catch (Exception e) {
            log.error("Erreur publishDecision: {}", e.getMessage());
        }
    }
}