package com.safefeed.content.service;

import com.safefeed.content.config.ModerationProperties;
import com.safefeed.content.dto.AnalyzeResponse;
import com.safefeed.content.model.Content;
import com.safefeed.content.model.ModerationStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ModerationPolicy {

    private final ModerationProperties properties;

    public void apply(Content content, AnalyzeResponse response) {

        double risk = calculateImprovedRisk(response);

        content.setToxicityScore(response.getToxicityScore());
        content.setOverallRisk(risk);
        content.setConfidence(risk);

        if (risk < properties.getSafe()) {
            content.setModerationStatus(ModerationStatus.SAFE);
            content.setSafe(true);
            content.setFlagged(false);
        }
        else if (risk < properties.getReview()) {
            content.setModerationStatus(ModerationStatus.REVIEW);
            content.setSafe(false);
            content.setFlagged(true);
        }
        else {
            content.setModerationStatus(ModerationStatus.BLOCK);
            content.setSafe(false);
            content.setFlagged(true);
        }
    }

    // 🔥 Improved risk logic
    private double calculateImprovedRisk(AnalyzeResponse response) {

        // Example: weighted scoring
        double toxicityWeight = 0.7;
        double overallWeight = 0.3;

        return (response.getToxicityScore() * toxicityWeight)
                + (response.getOverallRisk() * overallWeight);
    }
}