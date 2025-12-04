package com.junbetterway.learnai.vector.search;

import lombok.Builder;
import lombok.Data;
import org.springframework.validation.annotation.Validated;

/**
 * @author junbetterway
 */
@Data
@Builder
@Validated
public class VectorSearchFilter {
    private String collectionName;
    private String query;
    private Integer maxResults;
    private Double minScore;
}
