package com.junbetterway.learnai.config;

import com.junbetterway.learnai.aiservice.BasicAiService;
import com.junbetterway.learnai.aiservice.TicketAiService;
import com.junbetterway.learnai.aiservice.TradeSystemIdExtractorAiService;
import com.junbetterway.learnai.aiservice.UserIntentClassifier;
import com.junbetterway.learnai.config.properties.RagOpenAiProperties;
import com.junbetterway.learnai.tools.TradeDatabaseTool;
import com.junbetterway.learnai.vector.registry.EmbeddingStoreRegistry;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiChatModelName;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

/**
 * @author junbetterway
 */
@Configuration
@EnableConfigurationProperties(RagOpenAiProperties.class)
public class RagOpenAiConfig {

    @Bean
    public ChatModel chatLanguageModel(RagOpenAiProperties ragOpenAiProperties) {
        return OpenAiChatModel.builder()
                .apiKey(ragOpenAiProperties.getApiKey())
                .modelName(resolveLanguageModel(ragOpenAiProperties.getModel()))
                .temperature(ragOpenAiProperties.getTemperature())
                .logRequests(ragOpenAiProperties.isLogRequest())
                .logResponses(ragOpenAiProperties.isLogResponse())
                .build();
    }

    @Bean
    public BasicAiService basicAiService(ChatModel chatModel) {
        return AiServices.builder(BasicAiService.class)
                .chatModel(chatModel)
                .chatMemoryProvider(chatMemoryProvider())
                .build();
    }

    @Bean
    public ChatMemoryProvider chatMemoryProvider() {
        return memoryId -> MessageWindowChatMemory.withMaxMessages(20);
    }

    @Bean
    public ContentRetriever ticketContentRetriever(EmbeddingModel embeddingModel, EmbeddingStoreRegistry embeddingStoreRegistry) {
        return EmbeddingStoreContentRetriever.builder()
                .embeddingStore(embeddingStoreRegistry.getOrDefault("ticket_collection"))
                .embeddingModel(embeddingModel)
                .maxResults(3)
                .minScore(0.7)
                .build();
    }


    @Bean
    public TicketAiService knowledgeBaseAssistant(
            ChatModel chatModel,
            ContentRetriever ticketContentRetriever,
            TradeDatabaseTool tradeDatabaseTool
    ) {
        return AiServices.builder(TicketAiService.class)
                .chatModel(chatModel)
                .chatMemoryProvider(chatMemoryProvider())
                .contentRetriever(ticketContentRetriever)
                .tools(tradeDatabaseTool)
                .build();
    }

    @Bean
    public UserIntentClassifier userIntentClassifier(ChatModel chatModel) {
        return AiServices.builder(UserIntentClassifier.class)
                .chatMemoryProvider(chatMemoryProvider())
                .chatModel(chatModel)
                .build();
    }

    @Bean
    public TradeSystemIdExtractorAiService tradeSystemIdExtractorAiService(ChatModel chatModel) {
        return AiServices.builder(TradeSystemIdExtractorAiService.class)
                .chatModel(chatModel)
                .build();
    }

    private static OpenAiChatModelName resolveLanguageModel(String model) {
        return Arrays.stream(OpenAiChatModelName.values())
                .filter(supportedModel -> supportedModel.toString().equalsIgnoreCase(model))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Failed to resolve supported LLM from: '%s'".formatted(model)));
    }

}
