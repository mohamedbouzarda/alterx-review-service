package com.dxc.review_service.infrastructure.changeservice;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.UUID;

@FeignClient(name = "change-service", url = "${feign.clients.change-service.url}")
public interface ChangeServiceFeignClient {

    @GetMapping("/changes/ids")
    PageResponse<UUID> getChangeIds(
            @RequestParam("changeClientCampusId") String campusId,
            @RequestParam("page") int page,
            @RequestParam("size") int size
    );
}