package com.safefeed.content.dto;

public class AnalyzeResponse {

    private Double toxicityScore;
    private Double overallRisk;

    public AnalyzeResponse() {
    }

    public Double getToxicityScore() {
        return toxicityScore;
    }

    public void setToxicityScore(Double toxicityScore) {
        this.toxicityScore = toxicityScore;
    }

    public Double getOverallRisk() {
        return overallRisk;
    }

    public void setOverallRisk(Double overallRisk) {
        this.overallRisk = overallRisk;
    }
}