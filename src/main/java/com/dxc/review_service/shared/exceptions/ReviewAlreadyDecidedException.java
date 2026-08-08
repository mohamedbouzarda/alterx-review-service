package com.dxc.review_service.shared.exceptions;

import org.springframework.http.HttpStatus;

public class ReviewAlreadyDecidedException
        extends ApplicationException {

    public ReviewAlreadyDecidedException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}