package com.dxc.review_service.infrastructure.changeservice;

import com.dxc.review_service.domain.review.gateways.IChangeServiceClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@Primary
@Slf4j
public class MockChangeServiceClient implements IChangeServiceClient {

    @Override
    public List<UUID> getChangeIdsByCompany(String companyId) {
        log.info("MOCK — getChangeIdsByCompany: {}", companyId);
        if ("campus-test".equals(companyId)) {
            return List.of(
                    UUID.fromString("11111111-1111-1111-1111-111111111111"),
                    UUID.fromString("22222222-2222-2222-2222-222222222222"),
                    UUID.fromString("33333333-3333-3333-3333-333333333333"),
                    UUID.fromString("44444444-4444-4444-4444-444444444444")
            );
        }
        return List.of();
    }
}