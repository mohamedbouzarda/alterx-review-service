package com.dxc.review_service.infrastructure.changeservice;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.security.oauth2.client.*;
import org.springframework.stereotype.Component;

@Component
public class ClientCredentialsFeignInterceptor implements RequestInterceptor {

    private static final String REGISTRATION_ID = "change-service";
    private final OAuth2AuthorizedClientManager authorizedClientManager;

    public ClientCredentialsFeignInterceptor(OAuth2AuthorizedClientManager authorizedClientManager) {
        this.authorizedClientManager = authorizedClientManager;
    }

    @Override
    public void apply(RequestTemplate template) {
        OAuth2AuthorizeRequest request = OAuth2AuthorizeRequest
                .withClientRegistrationId(REGISTRATION_ID)
                .principal(REGISTRATION_ID)
                .build();

        OAuth2AuthorizedClient authorizedClient = authorizedClientManager.authorize(request);
        if (authorizedClient == null) {
            throw new IllegalStateException("Impossible d'obtenir un token pour " + REGISTRATION_ID);
        }
        template.header("Authorization", "Bearer " + authorizedClient.getAccessToken().getTokenValue());
    }
}