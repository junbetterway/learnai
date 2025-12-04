package com.junbetterway.learnai.chat.api;

import com.junbetterway.learnai.chat.ChatAuthenticationService;
import com.junbetterway.learnai.chat.model.ChatMessage;
import com.junbetterway.learnai.integration.chats.api.MessagesApi;
import com.junbetterway.learnai.integration.chats.model.MessageEditData;
import com.junbetterway.learnai.integration.chats.model.MessageIDsInner;
import com.junbetterway.learnai.integration.chats.model.SendMessageRequestInner;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author junbetterway
 */
@Service
@RequiredArgsConstructor
public class ChatMessageApiService {

    private final ChatAuthenticationService chatAuthenticationService;
    private final MessagesApi messagesApi;

    public ChatMessage send(ChatMessage message) {
        messagesApi.getApiClient().setBearerToken(chatAuthenticationService.generateToken());

        SendMessageRequestInner sendMessageRequest = SendMessageRequestInner.builder()
                .idempotencyKey(message.getIdempotencyKey())
                .sender(message.getSenderId())
                .custom(message.getCustom())
                .type(message.getType())
                .text(message.getText())
                .build();

        String messageId = messagesApi.sendMessage(chatAuthenticationService.getAppId(), message.getConversationId(), List.of(sendMessageRequest))
                .stream()
                .findFirst()
                .map(MessageIDsInner::getId)
                .orElseThrow(() -> new IllegalStateException("Failed to send chat message via API"));


        return message.toBuilder()
                .id(messageId)
                .build();
    }

    public void update(ChatMessage message) {
        messagesApi.getApiClient().setBearerToken(chatAuthenticationService.generateToken());

        MessageEditData messageEditData = MessageEditData.builder()
                .text(message.getText())
                .custom(message.getCustom())
                .build();

        messagesApi.editMessage(chatAuthenticationService.getAppId(), message.getConversationId(), message.getId(), messageEditData);
    }

}
