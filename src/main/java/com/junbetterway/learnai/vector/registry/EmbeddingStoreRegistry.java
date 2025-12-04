package com.junbetterway.learnai.vector.registry;

import com.junbetterway.learnai.config.properties.VectorStoreProperties;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.qdrant.QdrantEmbeddingStore;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * This registry manages {@link EmbeddingStore} instances for different collections.
 *
 * @author junbetterway
 */
@Validated
@RequiredArgsConstructor
public class EmbeddingStoreRegistry {

    private final VectorStoreProperties vectorStoreProperties;
    private final Map<String, EmbeddingStore<TextSegment>> embeddingStoreMap = new ConcurrentHashMap<>();

    public EmbeddingStore<TextSegment> getOrDefault(@NotBlank String collectionName) {
        return embeddingStoreMap.computeIfAbsent(collectionName, newCollection -> newEmbeddingStore(collectionName));
    }

    private EmbeddingStore<TextSegment> newEmbeddingStore(String collectionName) {
        QdrantEmbeddingStore.Builder embeddingStoreBuilder = QdrantEmbeddingStore.builder()
                .collectionName(collectionName)
                .apiKey(vectorStoreProperties.getApiKey())
                .useTls(vectorStoreProperties.isUseTls())
                .host(vectorStoreProperties.getHost());
        Optional.ofNullable(vectorStoreProperties.getPort())
                .ifPresent(embeddingStoreBuilder::port);
        return embeddingStoreBuilder.build();
    }

}
