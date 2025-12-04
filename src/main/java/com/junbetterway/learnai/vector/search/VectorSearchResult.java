package com.junbetterway.learnai.vector.search;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

/**
 * Raw vector search result coming from the embedding store.
 *
 * @author junbetterway
 */
@Data
@Builder
public class VectorSearchResult {
    private final String entityId;
    private final String embeddingId;
    private final Double score;
    private final Map<String, Object> metaData;
}
