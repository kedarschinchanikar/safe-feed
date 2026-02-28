package com.safefeed.content.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "moderation.thresholds")
public class ModerationProperties {

    private double safe;
    private double review;
}
