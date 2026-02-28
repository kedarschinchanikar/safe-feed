package com.safefeed.content.service;

import com.safefeed.content.dto.AnalyzeResponse;
import com.safefeed.content.dto.ContentUploadedEvent;
import com.safefeed.content.model.Content;
import com.safefeed.content.model.ModerationStatus;
import com.safefeed.content.repository.ContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.retrytopic.TopicSuffixingStrategy;
import org.springframework.stereotype.Service;
import org.springframework.kafka.core.KafkaTemplate;

@Service
@RequiredArgsConstructor
public class ContentModerationConsumer {

    private final ContentRepository repository;
    private final MLServiceClient mlServiceClient;
    private final ModerationPolicy moderationPolicy;
    private final KafkaTemplate<String, Content> kafkaTemplate;

    /**
     * 🔥 MAIN CONSUMER WITH RETRY + DLT
     */
    @RetryableTopic(
            attempts = "3",
            dltTopicSuffix = "-dlt",
            topicSuffixingStrategy = TopicSuffixingStrategy.SUFFIX_WITH_INDEX_VALUE
    )
    @KafkaListener(
            topics = "content-created-topic",
            groupId = "content-group"
    )
    public void handleContentCreated(ContentUploadedEvent event) {

        System.out.println("🔥 EVENT RECEIVED: " + event.getContentId());

        Content content = repository.findById(event.getContentId())
                .orElseThrow(() -> new RuntimeException("Content not found"));

        AnalyzeResponse response = mlServiceClient.analyzeContent(content);

        // Apply multi-level moderation logic
        moderationPolicy.apply(content, response);

        repository.save(content);

        System.out.println("✅ Moderation Status: " + content.getModerationStatus());

        // 🚀 HUMAN REVIEW QUEUE
        if (content.getModerationStatus() == ModerationStatus.REVIEW) {
            kafkaTemplate.send("content-review-topic", content);
            System.out.println("🧑‍⚖️ Sent to human review queue: " + content.getId());
        }

        System.out.println("🚀 Content Moderated & Saved: " + content.getId());
    }

    /**
     * 💀 DEAD LETTER TOPIC HANDLER
     * This gets called when all retries fail
     */
    @DltHandler
    public void handleDlt(ContentUploadedEvent event) {

        System.out.println("💀 SENT TO DEAD LETTER TOPIC: " + event.getContentId());

        // Optional: mark content as REVIEW or BLOCK
        repository.findById(event.getContentId()).ifPresent(content -> {
            content.setModerationStatus(ModerationStatus.REVIEW);
            repository.save(content);
        });

        // Here you could:
        // - Save failure reason
        // - Notify admin
        // - Trigger alert
    }
}