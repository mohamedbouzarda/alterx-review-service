package com.dxc.review_service.application.review.services;

import com.dxc.review_service.domain.review.gateways.IChangeServiceClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ChangeOwnershipVerifier {

    private final IChangeServiceClient changeServiceClient;

    public void verifyOwnership(UUID changeId, String companyId) {
        var companyChangeIds = changeServiceClient.getChangeIdsByCompany(companyId);
        if (!companyChangeIds.contains(changeId)) {
            log.warn("Accès refusé: changeId={} n'appartient pas à company={}", changeId, companyId);
            throw new AccessDeniedException("Cette review n'appartient pas à votre company");
        }
    }
}