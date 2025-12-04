package com.junbetterway.learnai.vector.model;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents a domain object that can be converted into vector embeddings.
 *
 * @author junbetterway
 */
public interface Vectorizable {

    String ENTITY_ID_KEY = "entityId";

    /**
     * Returns the ID to be used to reference all embeddings derived from this entity.
     */
    String getEntityId();

    /**
     * Returns the timestamp of when the entity was last synced with the vector store.
     */
    LocalDateTime getVectorSyncedAt();

    /**
     * Returns the textual representation of this entity for embedding/vectorization.
     */
    String toEmbeddingText();

    /**
     * Returns the additional metadata associated with the vector embeddings. Default is empty.
     */
    default Map<String, Object> getAdditionalVectorMetaData() {
        return new HashMap<>();
    }

    /**
     * Returns the text splitter to use when segmenting the entity for embedding. Default is SENTENCE.
     */
    default TextSplitterType getTextSplitterType() {
        return TextSplitterType.PARAGRAPH;
    }

}
