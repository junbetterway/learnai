package com.junbetterway.learnai.config;

import com.junbetterway.learnai.config.properties.VectorStoreProperties;
import com.junbetterway.learnai.vector.registry.EmbeddingStoreRegistry;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author junbetterway
 */
@Configuration
@EnableConfigurationProperties(VectorStoreProperties.class)
public class VectorStoreConfig {

    @Bean
    public EmbeddingStoreRegistry vectorStoreRegistry(VectorStoreProperties vectorStoreProperties) {
        return new EmbeddingStoreRegistry(vectorStoreProperties);
    }

}
