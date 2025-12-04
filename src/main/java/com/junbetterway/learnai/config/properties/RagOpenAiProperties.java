package com.junbetterway.learnai.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author junbetterway
 */
@Data
@ConfigurationProperties(prefix = "learn-ai.rag.open-ai")
public class RagOpenAiProperties {
    private String apiKey;
    private String model;
    private Double temperature;
    private boolean logRequest;
    private boolean logResponse;
}
