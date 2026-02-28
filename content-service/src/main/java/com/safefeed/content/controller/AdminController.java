package com.safefeed.content.controller;

import com.safefeed.content.model.*;
import com.safefeed.content.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final ContentRepository repository;
    private final ModerationAuditRepository auditRepository;

    @GetMapping("/review")
    public List<Content> getPending() {
        return repository.findByModerationStatus(
                ModerationStatus.REVIEW);
    }

    @PostMapping("/review/{id}/approve")
    public void approve(@PathVariable Long id) {

        Content content = repository.findById(id)
                .orElseThrow();

        ModerationStatus oldStatus = content.getModerationStatus();

        content.setModerationStatus(ModerationStatus.SAFE);
        repository.save(content);

        auditRepository.save(
                ModerationAudit.builder()
                        .contentId(id)
                        .oldStatus(oldStatus)
                        .newStatus(ModerationStatus.SAFE)
                        .actionBy("ADMIN")
                        .timestamp(Instant.now())
                        .build()
        );
    }

    @PostMapping("/review/{id}/reject")
    public void reject(@PathVariable Long id) {

        Content content = repository.findById(id)
                .orElseThrow();

        ModerationStatus oldStatus = content.getModerationStatus();

        content.setModerationStatus(ModerationStatus.BLOCK);
        repository.save(content);

        auditRepository.save(
                ModerationAudit.builder()
                        .contentId(id)
                        .oldStatus(oldStatus)
                        .newStatus(ModerationStatus.BLOCK)
                        .actionBy("ADMIN")
                        .timestamp(Instant.now())
                        .build()
        );
    }
}