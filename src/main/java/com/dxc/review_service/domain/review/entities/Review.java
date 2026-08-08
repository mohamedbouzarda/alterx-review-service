package com.dxc.review_service.domain.review.entities;

import com.dxc.review_service.domain.review.enums.DecisionStatus;
import com.dxc.review_service.domain.review.events.OutsourcingDecisionRecordedEvent;
import com.dxc.review_service.domain.review.valueobjects.Justification;
import com.dxc.review_service.shared.exceptions.ReviewAlreadyDecidedException;
import lombok.AccessLevel;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Getter
public class Review {

    private final UUID id;
    private final UUID changeId;
    private String outsourcingManagerId;
    private DecisionStatus decision;
    private Justification justification;
    private final LocalDateTime createdAt;
    private LocalDateTime decidedAt;

    @Getter(AccessLevel.NONE)
    private final List<Object> domainEvents = new ArrayList<>();

    private Review(UUID id, UUID changeId, String outsourcingManagerId,
                   DecisionStatus decision, Justification justification,
                   LocalDateTime createdAt, LocalDateTime decidedAt) {
        this.id = id;
        this.changeId = changeId;
        this.outsourcingManagerId = outsourcingManagerId;
        this.decision = decision;
        this.justification = justification;
        this.createdAt = createdAt;
        this.decidedAt = decidedAt;
    }

    public static Review create(UUID changeId) {
        return new Review(UUID.randomUUID(), changeId, null,
                DecisionStatus.PENDING, null, LocalDateTime.now(), null);
    }

    public static Review reconstitue(UUID id, UUID changeId, String outsourcingManagerId,
                                     DecisionStatus decision, String justificationText,
                                     LocalDateTime createdAt, LocalDateTime decidedAt) {
        Justification justification = justificationText != null
                ? Justification.reconstitue(justificationText) : null;
        return new Review(id, changeId, outsourcingManagerId, decision,
                justification, createdAt, decidedAt);
    }

    public void approve(String outsourcingManagerId, Justification justification) {
        checkNotAlreadyDecided();
        this.outsourcingManagerId = outsourcingManagerId;
        this.decision = DecisionStatus.APPROVED;
        this.justification = justification;
        this.decidedAt = LocalDateTime.now();
        domainEvents.add(OutsourcingDecisionRecordedEvent.of(
                changeId.toString(), "APPROVED", justification.value()));
    }

    public void reject(String outsourcingManagerId, Justification justification) {
        checkNotAlreadyDecided();
        this.outsourcingManagerId = outsourcingManagerId;
        this.decision = DecisionStatus.REJECTED;
        this.justification = justification;
        this.decidedAt = LocalDateTime.now();
        domainEvents.add(OutsourcingDecisionRecordedEvent.of(
                changeId.toString(), "REJECTED", justification.value()));
    }

    public void requestRework(String outsourcingManagerId, Justification justification) {
        checkNotAlreadyDecided();
        this.outsourcingManagerId = outsourcingManagerId;
        this.decision = DecisionStatus.REWORK;
        this.justification = justification;
        this.decidedAt = LocalDateTime.now();
        domainEvents.add(OutsourcingDecisionRecordedEvent.of(
                changeId.toString(), "REQUEST_REWORK", justification.value()));
    }

    public List<Object> pullDomainEvents() {
        List<Object> events = Collections.unmodifiableList(new ArrayList<>(domainEvents));
        domainEvents.clear();
        return events;
    }

    private void checkNotAlreadyDecided() {
        if (this.decision != DecisionStatus.PENDING) {
            throw new ReviewAlreadyDecidedException("Review déjà décidée: " + this.decision);
        }
    }
}