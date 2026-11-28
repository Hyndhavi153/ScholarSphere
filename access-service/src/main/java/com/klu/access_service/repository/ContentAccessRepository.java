package com.klu.access_service.repository;

import com.klu.access_service.entity.ContentAccess;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContentAccessRepository
        extends JpaRepository<ContentAccess, Long> {

    List<ContentAccess> findByUsernameAndContentId(
            String username,
            Long contentId
    );
}