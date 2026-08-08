package com.dxc.review_service.infrastructure.userservice;

import com.dxc.review_service.infrastructure.changeservice.ClientCredentialsFeignInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "user-service",
        url = "${user-service.url}",
        configuration = ClientCredentialsFeignInterceptor.class
)
public interface UserServiceFeignClient {

    @GetMapping("/users/{userId}")
    UserResponse getUserById(@PathVariable("userId") String userId);

    record UserResponse(
            String id,
            String companyId,
            String firstName,
            String lastName
    ) {}
}