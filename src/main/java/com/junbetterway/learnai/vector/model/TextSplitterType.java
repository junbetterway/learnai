package com.junbetterway.learnai.vector.model;

/**
 * Defines strategies for splitting text into smaller chunks/segments.
 * This improves vector embeddings quality and retrieval performance.
 *
 * @author junbetterway
 */
public enum TextSplitterType {
    WORD, SENTENCE, PARAGRAPH;
}
