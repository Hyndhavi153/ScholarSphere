package com.klu.content_service.controller;

import com.klu.content_service.entity.Content;
import com.klu.content_service.repository.ContentRepository;
import com.klu.content_service.client.AccessClient;
import com.klu.content_service.client.AccessResponse;
import com.klu.content_service.client.UsageClient;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/content")
public class ContentController {

    private final ContentRepository repository;
    private final UsageClient usageClient;
    private final AccessClient accessClient;

    public ContentController(ContentRepository repository,
                             UsageClient usageClient,
                             AccessClient accessClient) {

        this.repository = repository;
        this.usageClient = usageClient;
        this.accessClient = accessClient;
    }

    // Create Content
    @PostMapping
    public Content create(@RequestBody Content content) {
        return repository.save(content);
    }

    // Get All Content
    @GetMapping
    public List<Content> getAll() {
        return repository.findAll();
    }

    // Get Content By ID
    @GetMapping("/{id}")
    public Content getById(@PathVariable Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Content not found"));
    }

    // Read Content - Check Access First, Then Record Usage
    @GetMapping("/{id}/read")
    public Content readContent(@PathVariable Long id,
                               @RequestParam String username) {

        // Step 1: Check whether user has access
        AccessResponse response =
                accessClient.checkAccess(username, id);

        // Step 2: Reject if access is not granted
        if (!response.isAccess()) {
            throw new RuntimeException("Access denied");
        }

        // Step 3: Get the content
        Content content = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Content not found"));

        // Step 4: Record usage
        usageClient.recordUsage(username, id, "READ");

        // Step 5: Return content
        return content;
    }

    // Update Content
    @PutMapping("/{id}")
    public Content update(@PathVariable Long id,
                          @RequestBody Content newContent) {

        Content content = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Content not found"));

        content.setTitle(newContent.getTitle());
        content.setAuthor(newContent.getAuthor());
        content.setType(newContent.getType());

        return repository.save(content);
    }

    // Delete Content
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {

        repository.deleteById(id);

        return "Content deleted successfully";
    }

    // Check which Content Service instance handles the request
    @GetMapping("/instance")
    public String getInstance() {
        return "Content Service instance is running on port "
                + System.getProperty("server.port");
    }

}