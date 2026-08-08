package com.dxc.review_service.infrastructure.web;

import com.dxc.review_service.infrastructure.messaging
        .ChangeSubmittedToReviewListener;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
public class TestController {

    private final ChangeSubmittedToReviewListener listener;

    @PostMapping("/simulate-submitted-to-review")
    public ResponseEntity<Void> simulate(
            @RequestBody String jsonPayload) {
        listener.onChangeSubmittedToReview(jsonPayload);
        return ResponseEntity.ok().build();
    }
}