package com.safefeed.content.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModerationAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long contentId;

    @Enumerated(EnumType.STRING)
    private ModerationStatus oldStatus;

    @Enumerated(EnumType.STRING)
    private ModerationStatus newStatus;

    private String actionBy; // ADMIN / ML / DLT

    private Instant timestamp;
}
