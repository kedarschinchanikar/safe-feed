package com.safefeed.content.repository;

import com.safefeed.content.model.ModerationAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModerationAuditRepository
        extends JpaRepository<ModerationAudit, Long> {
}
