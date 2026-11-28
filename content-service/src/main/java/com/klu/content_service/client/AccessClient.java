package com.klu.content_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ACCESS-SERVICE")
public interface AccessClient {

    @GetMapping("/access/check/{username}/{contentId}")
    AccessResponse checkAccess(
            @PathVariable String username,
            @PathVariable Long contentId);
}