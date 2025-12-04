package com.junbetterway.learnai.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author junbetterway
 */
@Data
@ConfigurationProperties(prefix = "learn-ai.vector.embedding")
public class VectorEmbeddingProperties {
    private String apiKey;
    private String model;
    private Integer maxSegmentSize;
    private Integer maxOverlapSize;
    private boolean logRequest;
    private boolean logResponse;
}
