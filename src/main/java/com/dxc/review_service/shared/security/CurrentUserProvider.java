package com.dxc.review_service.shared.security;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

@Component
public class CurrentUserProvider {

    public String getCurrentUserId() {
        return getJwt().getSubject();
    }

    public String getCurrentUserCompanyId() {
        // ⚠️ Nom du claim à confirmer avec l'équipe
        return getJwt().getClaimAsString("companyId");
    }

    private Jwt getJwt() {
        return (Jwt) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}