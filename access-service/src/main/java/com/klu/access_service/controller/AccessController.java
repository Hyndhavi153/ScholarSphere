
package com.klu.access_service.controller;

import com.klu.access_service.entity.ContentAccess;
import com.klu.access_service.repository.ContentAccessRepository;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/access")
public class AccessController {

    private final ContentAccessRepository repository;

    public AccessController(ContentAccessRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/grant")
    public Map<String, Object> grant(
            @RequestBody ContentAccess access) {

        if (access.getAccessType() == null
                || access.getAccessType().isBlank()) {
            access.setAccessType("READ");
        }

        ContentAccess savedAccess = repository.save(access);

        return Map.of(
                "message", "Access granted",
                "username", savedAccess.getUsername(),
                "contentId", savedAccess.getContentId(),
                "accessType", savedAccess.getAccessType()
        );
    }

    @GetMapping("/check/{username}/{contentId}")
    public Map<String, Object> check(
            @PathVariable String username,
            @PathVariable Long contentId) {

        boolean allowed = !repository
                .findByUsernameAndContentId(username, contentId)
                .isEmpty();

        return Map.of(
                "username", username,
                "contentId", contentId,
                "access", allowed
        );
    }
}
