package com.junbetterway.learnai.vector.registry;

import com.junbetterway.learnai.config.properties.VectorEmbeddingProperties;
import com.junbetterway.learnai.vector.model.TextSplitterType;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.splitter.DocumentByParagraphSplitter;
import dev.langchain4j.data.document.splitter.DocumentBySentenceSplitter;
import dev.langchain4j.data.document.splitter.DocumentByWordSplitter;
import dev.langchain4j.model.TokenCountEstimator;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author junbetterway
 */
@Component
@Validated
@RequiredArgsConstructor
public class TextSplitterRegistry {

    private final VectorEmbeddingProperties vectorEmbeddingProperties;
    private final TokenCountEstimator tokenCountEstimator;

    private final Map<TextSplitterType, DocumentSplitter> documentSplitterMap = new ConcurrentHashMap<>();

    public DocumentSplitter getOrDefault(@NotNull TextSplitterType textSplitterType) {
        return documentSplitterMap.computeIfAbsent(textSplitterType, newType -> newDocumentSplitter(textSplitterType));
    }

    private DocumentSplitter newDocumentSplitter(TextSplitterType textSplitterType) {
        Integer maxSegmentSizeInChars = vectorEmbeddingProperties.getMaxSegmentSize();
        Integer maxOverlapSizeInChars = vectorEmbeddingProperties.getMaxOverlapSize();

        return switch (textSplitterType) {
            case WORD -> new DocumentByWordSplitter(maxSegmentSizeInChars, maxOverlapSizeInChars, tokenCountEstimator);
            case SENTENCE -> new DocumentBySentenceSplitter(maxSegmentSizeInChars, maxOverlapSizeInChars, tokenCountEstimator);
            case PARAGRAPH -> new DocumentByParagraphSplitter(maxSegmentSizeInChars, maxOverlapSizeInChars, tokenCountEstimator);
        };
    }

}
