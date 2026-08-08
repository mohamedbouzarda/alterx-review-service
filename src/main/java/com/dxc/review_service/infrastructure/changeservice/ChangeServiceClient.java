package com.dxc.review_service.infrastructure.changeservice;

import com.dxc.review_service.domain.review.gateways.IChangeServiceClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class ChangeServiceClient implements IChangeServiceClient {

    private final ChangeServiceFeignClient feignClient;

    @Override
    public List<UUID> getChangeIdsByCompany(String companyId) {
        try {
            return feignClient.getChangeIdsByCompany(companyId);
        } catch (Exception e) {
            log.error("Erreur getChangeIdsByCompany {}: {}", companyId, e.getMessage());
            return List.of();
        }
    }
}