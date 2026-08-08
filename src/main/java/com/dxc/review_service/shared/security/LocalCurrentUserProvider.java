package com.dxc.review_service.shared.security;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("local")
public class LocalCurrentUserProvider extends CurrentUserProvider {

    @Override
    public String getCurrentUserId() {
        return "test-outsourcing-manager";
    }

    @Override
    public String getCurrentUserCompanyId() {
        return "campus-test";
    }
}