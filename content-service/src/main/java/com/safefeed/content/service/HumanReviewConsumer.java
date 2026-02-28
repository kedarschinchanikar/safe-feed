package com.safefeed.content.service;

import com.safefeed.content.model.Content;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class HumanReviewConsumer {

    @KafkaListener(topics = "content-review-topic", groupId = "review-group")
    public void handleReview(Content content) {
        System.out.println("🧑‍⚖️ Content awaiting human review: " + content.getId());
    }
}
