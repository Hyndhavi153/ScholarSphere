package com.klu.UsageService.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.UsageService.entity.UsageRecord;
import com.klu.UsageService.repository.UsageRepository;

@RestController
@RequestMapping("/usage")
public class UsageController {

    @Autowired
    private UsageRepository repository;

    @PostMapping("/record")
    public UsageRecord recordUsage(
            @RequestParam String username,
            @RequestParam Long contentId,
            @RequestParam String action) {

        UsageRecord record =
                new UsageRecord(username, contentId, action);

        return repository.save(record);
    }

    @GetMapping
    public List<UsageRecord> getUsage() {

        return repository.findAll();
    }
}