package com.dxc.review_service.shared.handler;

import java.time.LocalDateTime;

public record ExceptionResponse(
        int status,
        String message,
        LocalDateTime timestamp
) {}