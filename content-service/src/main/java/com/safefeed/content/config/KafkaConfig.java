package com.safefeed.content.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.retrytopic.RetryTopicConfigurationBuilder;
import org.springframework.kafka.retrytopic.RetryTopicConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;

@Configuration
@EnableKafka
public class KafkaConfig {

    // Main topic
    @Bean
    public NewTopic contentTopic() {
        return TopicBuilder.name("content-topic")
                .partitions(3)
                .replicas(1)
                .build();
    }

    // Retry + Dead Letter Topic Configuration
    @Bean
    public RetryTopicConfiguration retryTopicConfiguration(
            KafkaTemplate<String, Object> template) {

        return RetryTopicConfigurationBuilder
                .newInstance()
                .fixedBackOff(3000) // 3 sec delay
                .maxAttempts(3)     // total retries
                .dltSuffix("-dlt")
                .create(template);
    }
}
