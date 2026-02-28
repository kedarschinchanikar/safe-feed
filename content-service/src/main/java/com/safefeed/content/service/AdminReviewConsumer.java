package com.safefeed.content.service;

import com.safefeed.content.model.Content;
import com.safefeed.content.repository.ContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminReviewConsumer {

    private final ContentRepository repository;

    @KafkaListener(
            topics = "content-review-topic",
            groupId = "admin-review-group"
    )
    public void handleReview(Content content) {

        System.out.println("🧑‍⚖️ Content Pending Admin Review: " + content.getId());

        // We don't change status here.
        // Just log or trigger notification system if needed.
    }
}