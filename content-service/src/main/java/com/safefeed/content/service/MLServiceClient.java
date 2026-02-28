package com.safefeed.content.service;

import com.safefeed.content.dto.AnalyzeRequest;
import com.safefeed.content.dto.AnalyzeResponse;
import com.safefeed.content.model.Content;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class MLServiceClient {

    private final WebClient webClient;

    public MLServiceClient() {
        this.webClient = WebClient.builder()
                .baseUrl("http://localhost:8001")
                .build();
    }

    public AnalyzeResponse analyzeContent(Content content) {

        String combinedText =
                (content.getTitle() == null ? "" : content.getTitle()) + " " +
                        (content.getDescription() == null ? "" : content.getDescription());

        AnalyzeRequest request = new AnalyzeRequest(
                content.getTitle(),
                content.getDescription()
        );

        return webClient.post()
                .uri("/analyze")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(AnalyzeResponse.class)
                .block();
    }
}