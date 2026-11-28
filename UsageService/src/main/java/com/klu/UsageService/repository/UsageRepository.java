package com.klu.UsageService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.UsageService.entity.UsageRecord;

public interface UsageRepository extends JpaRepository<UsageRecord, Long> {

}