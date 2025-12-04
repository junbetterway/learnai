package com.junbetterway.learnai.vector;

import com.junbetterway.learnai.vector.model.VectorCollection;
import com.junbetterway.learnai.vector.model.Vectorizable;
import com.junbetterway.learnai.vector.registry.EmbeddingStoreRegistry;
import com.junbetterway.learnai.vector.registry.TextSplitterRegistry;
import com.junbetterway.learnai.vector.search.VectorSearchFilter;
import com.junbetterway.learnai.vector.search.VectorSearchResult;
import com.junbetterway.learnai.vector.search.VectorSearchResultEntity;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.Metadata;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingMatch;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.filter.comparison.IsEqualTo;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;

/**
 * @author junbetterway
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class VectorService {

    private final EmbeddingModel embeddingModel;
    private final TextSplitterRegistry textSplitterRegistry;
    private final EmbeddingStoreRegistry embeddingStoreRegistry;

    public void save(Vectorizable entity) {
        Class<?> clazz = entity.getClass();
        VectorCollection vectorCollection = clazz.getAnnotation(VectorCollection.class);

        log.info("Processing incoming entity: {}", entity);

        // Get the embedding store for this collection
        EmbeddingStore<TextSegment> embeddingStore = embeddingStoreRegistry.getOrDefault(vectorCollection.value());

        // Remove existing embeddings for this entity (if an update)
        // Make sure to configure "entityId" as payload index in Vector DB for filtering purposes
        if (entity.getVectorSyncedAt() != null) {
            embeddingStore.removeAll(new IsEqualTo(Vectorizable.ENTITY_ID_KEY, entity.getEntityId()));
        }

        // Determine the text splitter
        DocumentSplitter textSplitter = textSplitterRegistry.getOrDefault(entity.getTextSplitterType());

        // Split entity text into smaller segments
        Document entityAsDocument = Document.from(entity.toEmbeddingText());
        List<TextSegment> segments = textSplitter.split(entityAsDocument);

        // Prepare metadata for domain references
        Map<String, Object> domainReferenceMetaData = new HashMap<>(entity.getAdditionalVectorMetaData());
        domainReferenceMetaData.put(Vectorizable.ENTITY_ID_KEY, entity.getEntityId());

        // Generate and store the vector embeddings
        for (TextSegment segment : segments) {
            Embedding embedding = embeddingModel.embed(segment).content();
            segment.metadata().putAll(domainReferenceMetaData);
            embeddingStore.add(embedding, segment);
        }
    }

    public List<VectorSearchResult> search(@NotNull VectorSearchFilter searchFilter) {
        Embedding queryEmbedding = embeddingModel.embed(searchFilter.getQuery()).content();
        EmbeddingSearchRequest.EmbeddingSearchRequestBuilder searchRequestBuilder = EmbeddingSearchRequest.builder()
                .queryEmbedding(queryEmbedding);

        Optional.ofNullable(searchFilter.getMaxResults())
                .ifPresent(searchRequestBuilder::maxResults);

        Optional.ofNullable(searchFilter.getMinScore())
                .ifPresent(searchRequestBuilder::minScore);

        EmbeddingStore<TextSegment> embeddingStore = embeddingStoreRegistry.getOrDefault(searchFilter.getCollectionName());
        List<EmbeddingMatch<TextSegment>> embeddingMatches = embeddingStore.search(searchRequestBuilder.build()).matches();

        return embeddingMatches.stream()
                .map(VectorService::asVectorSearchResult)
                .toList();
    }

    /**
     * Performs a vector search using the given filter and hydrates the corresponding domain entities.
     * Returns a list of {@link VectorSearchResultEntity} containing each entity and its search score,
     * sorted by descending score.
     * <br><br>
     * Hydration is performed via the provided {@code fetchEntitiesByIdsMapper} function and entity IDs
     * are extracted from vector results using the {@code extractIdFromResult}.
     *
     * @param vectorSearchFilter        the vector search filter
     * @param extractIdsResultMapper    the function to extract the entity ID from a vector search result
     * @param fetchEntitiesByIdsMapper  the function to fetch entities by their IDs
     * @param <T>                       the domain entity type
     * @param <ID>                      the type of the entity ID
     * @return hydrated entities with vector scores and sorted by relevance
     */
    public <T, ID> List<VectorSearchResultEntity<T>> searchAndHydrate(
            VectorSearchFilter vectorSearchFilter,
            Function<VectorSearchResult, ID> extractIdsResultMapper,
            Function<List<ID>, Map<ID, T>> fetchEntitiesByIdsMapper
    ) {
        List<VectorSearchResult> vectorSearchResults = this.search(vectorSearchFilter);
        if (vectorSearchResults.isEmpty()) {
            return List.of();
        }

        List<ID> ids = vectorSearchResults.stream()
                .map(extractIdsResultMapper)
                .toList();
        Map<ID, T> entityMap = fetchEntitiesByIdsMapper.apply(ids);

        return vectorSearchResults.stream()
                .map(result -> {
                    ID id = extractIdsResultMapper.apply(result);
                    T entity = entityMap.get(id);
                    return Optional.ofNullable(entity).map(e -> new VectorSearchResultEntity<>(e, result.getScore()));
                })
                .flatMap(Optional::stream)
                .filter(Objects::nonNull)
                .sorted(Comparator.comparingDouble(VectorSearchResultEntity<T>::score).reversed())
                .toList();
    }

    private static VectorSearchResult asVectorSearchResult(EmbeddingMatch<TextSegment> match) {
        TextSegment segment = match.embedded();
        Metadata metadata = segment.metadata();

        return VectorSearchResult.builder()
                .entityId(metadata.getString(Vectorizable.ENTITY_ID_KEY))
                .embeddingId(match.embeddingId())
                .metaData(metadata.toMap())
                .score(match.score())
                .build();
    }

}
