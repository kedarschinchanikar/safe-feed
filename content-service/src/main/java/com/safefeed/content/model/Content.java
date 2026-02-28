package com.safefeed.content.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "content")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Content {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    private Long creatorId;

    private String category;

    // ===== ML Scores =====
    private Double toxicityScore;

    private Double overallRisk;

    @Column(nullable = true)
    private Double confidence;

    // ===== Moderation Fields =====
    @Enumerated(EnumType.STRING)
    @Column(nullable = true)
    private ModerationStatus moderationStatus;

    @Column(nullable = true)
    private Boolean safe;

    @Column(nullable = true)
    private Boolean flagged;

    // ===== Metadata =====
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}