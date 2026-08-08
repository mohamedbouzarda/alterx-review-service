package com.dxc.review_service.shared.security;

import org.springframework.context.annotation.Profile;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

@Component
@Profile("!local")
public class CurrentUserProvider {

    public String getCurrentUserId() {
      //  return getJwt().getSubject();
        try {
            return getJwt().getSubject();
        } catch (Exception e) {
            return "outsourcing-manager-id"; // TEMPORAIRE
        }

    }

    public String getCurrentUserCompanyId() {
        // Nom du claim a confirmer avec la config Keycloak
       // return getJwt().getClaimAsString("companyId");
        try {
            return getJwt().getClaimAsString("companyId");
        } catch (Exception e) {
            return "campus-test"; // TEMPORAIRE pour test frontend sans Keycloak
        }
    }

    private Jwt getJwt() {
        return (Jwt) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}