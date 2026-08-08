package com.dxc.review_service.infrastructure.userservice;

import com.dxc.review_service.domain.review.gateways.IUserServiceClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserServiceClient implements IUserServiceClient {

    private final UserServiceFeignClient userServiceFeignClient;

    @Override
    public String getCompanyIdByUserId(String userId) {
        try {
            UserServiceFeignClient.UserResponse response = userServiceFeignClient.getUserById(userId);
            return response != null ? response.companyId() : null;
        } catch (Exception e) {
            log.error("Erreur user-service: {}", e.getMessage());
            return null;
        }
    }
}