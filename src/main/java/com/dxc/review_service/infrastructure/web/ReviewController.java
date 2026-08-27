package com.dxc.review_service.infrastructure.web;

import com.dxc.review_service.application.review.commands.*;
import com.dxc.review_service.application.review.dtos.ReviewOutputDto;
import com.dxc.review_service.application.review.handlers.*;
import com.dxc.review_service.shared.security.CurrentUserProvider;
import jakarta.annotation.security.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final GetReviewsByCompanyHandler getHandler;
    private final ApproveReviewHandler approveHandler;
    private final RejectReviewHandler rejectHandler;
    private final ReworkReviewHandler reworkHandler;
    private final CurrentUserProvider currentUserProvider;

    @GetMapping
    @RolesAllowed("OUTSOURCING_MANAGER")
    public ResponseEntity<List<ReviewOutputDto>> getReviews() {
        return ResponseEntity.ok(getHandler.handle(currentUserProvider.getCurrentUserCompanyId()));
    }

    @PostMapping("/{id}/approve")
    @RolesAllowed("OUTSOURCING_MANAGER")
    public ResponseEntity<Void> approve(@PathVariable UUID id, @RequestBody DecisionRequest request) {
        String userId = currentUserProvider.getCurrentUserId();
        String companyId = currentUserProvider.getCurrentUserCompanyId();
        approveHandler.handle(new ApproveReviewCommand(id, userId, request.justification()), companyId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/reject")
    @RolesAllowed("OUTSOURCING_MANAGER")
    public ResponseEntity<Void> reject(@PathVariable UUID id, @RequestBody DecisionRequest request) {
        String userId = currentUserProvider.getCurrentUserId();
        String companyId = currentUserProvider.getCurrentUserCompanyId();
        rejectHandler.handle(new RejectReviewCommand(id, userId, request.justification()), companyId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/rework")
    @RolesAllowed("OUTSOURCING_MANAGER")
    public ResponseEntity<Void> rework(@PathVariable UUID id, @RequestBody DecisionRequest request) {
        String userId = currentUserProvider.getCurrentUserId();
        String companyId = currentUserProvider.getCurrentUserCompanyId();
        reworkHandler.handle(new ReworkReviewCommand(id, userId, request.justification()), companyId);
        return ResponseEntity.ok().build();
    }

    public record DecisionRequest(String justification) {}
}