package com.junbetterway.learnai.config;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.junbetterway.learnai.chat.ChatAuthenticationService;
import com.junbetterway.learnai.chat.api.ChatMessageApiService;
import com.junbetterway.learnai.config.properties.ChatProperties;
import com.junbetterway.learnai.integration.chats.api.MessagesApi;
import com.junbetterway.learnai.integration.chats.handler.ApiClient;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author junbetterway
 */
@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(ChatProperties.class)
public class ChatConfig {

    @Bean
    public ObjectMapper chatObjectMapper() {
        return new ObjectMapper()
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }


    @Bean
    public ChatMessageApiService chatMessageApiService(RestTemplateBuilder restTemplateBuilder, ChatAuthenticationService chatAuthenticationService) {
        ApiClient apiClient = new ApiClient(restTemplateBuilder.build());
        MessagesApi messagesApi = new MessagesApi(apiClient);
        return new ChatMessageApiService(chatAuthenticationService, messagesApi);
    }

}
