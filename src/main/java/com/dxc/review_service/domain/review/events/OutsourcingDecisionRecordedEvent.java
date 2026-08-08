package com.dxc.review_service.domain.review.events;

import java.util.UUID;

public record OutsourcingDecisionRecordedEvent(
        String eventId,
        String changeId,
        String decision,
        String justification
) {
    public static OutsourcingDecisionRecordedEvent of(
            String changeId, String decision, String justification) {
        return new OutsourcingDecisionRecordedEvent(
                UUID.randomUUID().toString(), changeId, decision, justification
        );
    }
}