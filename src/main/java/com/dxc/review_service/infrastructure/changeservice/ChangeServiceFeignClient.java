package com.dxc.review_service.infrastructure.changeservice;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.UUID;

@FeignClient(name = "change-service", url = "${change-service.url}")
public interface ChangeServiceFeignClient {

    // Chemin exact a confirmer avec Yassin
    @GetMapping("/changes/{companyId}")
    List<UUID> getChangeIdsByCompany(@PathVariable("companyId") String companyId);
}