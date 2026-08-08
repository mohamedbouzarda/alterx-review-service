package com.dxc.review_service.domain.review.gateways;

import com.dxc.review_service.domain.review.events.OutsourcingDecisionRecordedEvent;

public interface IReviewEventPublisher {
    void publishDecision(
            OutsourcingDecisionRecordedEvent event);
}