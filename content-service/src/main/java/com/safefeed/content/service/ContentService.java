package com.safefeed.content.service;

import com.safefeed.content.dto.ContentUploadedEvent;
import com.safefeed.content.model.Content;
import com.safefeed.content.repository.ContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContentService {

    private final ContentRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public Content createContent(Content content) {

        content.setCreatedAt(LocalDateTime.now());
        content.setToxicityScore(null);
        content.setOverallRisk(null);
        content.setFlagged(false);

        Content saved = repository.save(content);

        // 🔥 Publish event for async ML processing
        ContentUploadedEvent event =
                new ContentUploadedEvent(saved.getId());

        kafkaTemplate.send("content-created-topic", event);

        return saved;
    }

    public List<Content> getRankedFeed() {

        List<Content> all = repository.findAll();

        return all.stream()
                .filter(c -> Boolean.FALSE.equals(c.getFlagged()))
                .sorted((a, b) ->
                        Double.compare(calculateScore(b), calculateScore(a))
                )
                .toList();
    }

    private double calculateScore(Content content) {

        if (content.getToxicityScore() == null)
            return 0;

        double safetyScore =
                (1 - content.getToxicityScore()) * 0.5 +
                        (1 - content.getOverallRisk()) * 0.3;

        long hoursOld =
                java.time.Duration.between(
                        content.getCreatedAt(),
                        java.time.LocalDateTime.now()
                ).toHours();

        double recencyScore = 1.0 / (1 + hoursOld);

        return safetyScore + (recencyScore * 0.2);
    }

    public Content flagContent(Long id) {
        Content content = repository.findById(id).orElseThrow();
        content.setFlagged(true);
        return repository.save(content);
    }

    public Content unflagContent(Long id) {
        Content content = repository.findById(id).orElseThrow();
        content.setFlagged(false);
        return repository.save(content);
    }

    public Content getContentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Content not found"));
    }
}