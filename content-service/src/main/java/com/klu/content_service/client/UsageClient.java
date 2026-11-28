package com.klu.content_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "USAGESERVICE")
public interface UsageClient {

	@PostMapping("/usage/record")
	Object recordUsage(@RequestParam String username, @RequestParam Long contentId, @RequestParam String action);
}