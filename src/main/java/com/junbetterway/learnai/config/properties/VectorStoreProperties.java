package com.junbetterway.learnai.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author junbetterway
 */
@Data
@ConfigurationProperties(prefix = "learn-ai.vector.store")
public class VectorStoreProperties {
    private String apiKey;
    private String host;
    private Integer port;
    private boolean useTls;
}
