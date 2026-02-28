package com.safefeed.content.dto;

public class AnalyzeRequest {

    private String title;
    private String description;

    public AnalyzeRequest(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }
}