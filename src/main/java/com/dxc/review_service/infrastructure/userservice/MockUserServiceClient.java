package com.dxc.review_service.infrastructure.userservice;

import com.dxc.review_service.domain.review.gateways
        .IUserServiceClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
 @Primary

@Slf4j
public class MockUserServiceClient
        implements IUserServiceClient {

    @Override
    public String getCompanyIdByUserId(String userId) {
        log.info("MOCK user-service userId: {}", userId);
        return "OCP";
    }
}