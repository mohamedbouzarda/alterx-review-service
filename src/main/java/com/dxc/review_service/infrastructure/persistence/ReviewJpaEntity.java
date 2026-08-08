package com.dxc.review_service.infrastructure.persistence;

import com.dxc.review_service.domain.review.enums.DecisionStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "reviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewJpaEntity {

    @Id
    @Column(name = "id", nullable = false)
    private UUID id;

    @Column(name = "change_id", nullable = false, unique = true)
    private UUID changeId;

    @Column(name = "outsourcing_manager_id")
    private String outsourcingManagerId;

    @Enumerated(EnumType.STRING)
    @Column(name = "decision", nullable = false)
    private DecisionStatus decision;

    @Column(name = "justification_text")
    private String justificationText;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "decided_at")
    private LocalDateTime decidedAt;
}