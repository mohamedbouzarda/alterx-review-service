package com.dxc.review_service.domain.review.gateways;

import java.util.List;
import java.util.UUID;

public interface IChangeServiceClient {
    List<UUID> getChangeIdsByCompany(String companyId);
}