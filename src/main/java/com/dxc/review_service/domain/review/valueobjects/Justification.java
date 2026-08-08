package com.dxc.review_service.domain.review.valueobjects;

public record Justification(String value) {

    public static Justification of(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Justification ne peut pas être vide"
            );
        }
        return new Justification(value);
    }

    public static Justification reconstitue(String value) {
        return new Justification(value);
    }
}