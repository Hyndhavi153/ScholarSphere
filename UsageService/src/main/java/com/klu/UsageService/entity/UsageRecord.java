package com.klu.UsageService.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class UsageRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private Long contentId;

    private String action;

    public UsageRecord() {
    }

    public UsageRecord(String username, Long contentId, String action) {
        this.username = username;
        this.contentId = contentId;
        this.action = action;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public Long getContentId() {
        return contentId;
    }

    public String getAction() {
        return action;
    }
}