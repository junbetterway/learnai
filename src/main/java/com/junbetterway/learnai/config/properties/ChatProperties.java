package com.junbetterway.learnai.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author junbetterway
 */
@Data
@ConfigurationProperties(prefix = "learn-ai.chat")
public class ChatProperties {
    private String appId;
    private String appSecretKey;
    private String appBotId;
}
