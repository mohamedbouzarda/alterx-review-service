package com.dxc.review_service.shared.exceptions;

import org.springframework.http.HttpStatus;

public class ReviewNotFoundException
        extends ApplicationException {

    public ReviewNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}