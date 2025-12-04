package com.junbetterway.learnai.config;

import com.junbetterway.learnai.config.properties.VectorEmbeddingProperties;
import com.junbetterway.learnai.vector.registry.TextSplitterRegistry;
import dev.langchain4j.model.TokenCountEstimator;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.openai.OpenAiEmbeddingModel;
import dev.langchain4j.model.openai.OpenAiEmbeddingModelName;
import dev.langchain4j.model.openai.OpenAiTokenCountEstimator;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

/**
 * @author junbetterway
 */
@Configuration
@EnableConfigurationProperties(VectorEmbeddingProperties.class)
public class VectorEmbeddingConfig {

    @Bean
    public EmbeddingModel embeddingModel(VectorEmbeddingProperties vectorEmbeddingProperties) {
        return OpenAiEmbeddingModel.builder()
                .apiKey(vectorEmbeddingProperties.getApiKey())
                .modelName(resolveModelByName(vectorEmbeddingProperties.getModel()))
                .logRequests(vectorEmbeddingProperties.isLogRequest())
                .logResponses(vectorEmbeddingProperties.isLogResponse())
                .build();
    }

    @Bean
    public TokenCountEstimator tokenCountEstimator(VectorEmbeddingProperties vectorEmbeddingProperties) {
        return new OpenAiTokenCountEstimator(vectorEmbeddingProperties.getModel());
    }

    @Bean
    public TextSplitterRegistry textSplitterRegistry(VectorEmbeddingProperties vectorEmbeddingProperties, TokenCountEstimator tokenCountEstimator) {
        return new TextSplitterRegistry(vectorEmbeddingProperties, tokenCountEstimator);
    }

    private static OpenAiEmbeddingModelName resolveModelByName(String name) {
        return Arrays.stream(OpenAiEmbeddingModelName.values())
                .filter(model -> model.toString().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unsupported embedding model name: %s".formatted(name)));
    }

}
