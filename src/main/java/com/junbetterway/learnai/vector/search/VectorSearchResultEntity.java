package com.junbetterway.learnai.vector.search;

/**
 * Generic record to hold a vector search result entity along with its similarity score.
 *
 * @param entity    the domain entity affiliated to the result
 * @param score     the similarity score of the result
 * @param <T>       the type of the domain entity model
 * @author junbetterway
 */
public record  VectorSearchResultEntity<T> (T entity, double score) {

}
