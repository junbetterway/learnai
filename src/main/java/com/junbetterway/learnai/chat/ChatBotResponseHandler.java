package com.junbetterway.learnai.chat;

import com.junbetterway.learnai.chat.api.ChatMessageApiService;
import com.junbetterway.learnai.chat.bot.ChatBotResponder;
import com.junbetterway.learnai.chat.model.ChatMessage;
import com.junbetterway.learnai.chat.webhook.model.MessageData;
import com.junbetterway.learnai.chat.webhook.model.MessageSentEvent;
import com.junbetterway.learnai.config.properties.ChatProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.Map;
import java.util.Optional;

/**
 * @author junbetterway
 */
@Slf4j
@Component
@Transactional
@RequiredArgsConstructor
public class ChatBotResponseHandler {

    private final ChatBotResponder chatBotResponder;
    private final ChatProperties chatProperties;
    private final ChatMessageApiService chatMessageApiService;

    @Async
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handle(MessageSentEvent event) {
        MessageData messageData = event.getData();
        if (isFromAppBot(messageData)) {
            return;
        }

        ChatMessage botAckChatMessage = acknowledgeUserMessage(messageData);
        processUserMessage(messageData, botAckChatMessage);
    }

    private boolean isFromAppBot(MessageData messageData) {
        return Optional.ofNullable(messageData.getMessage())
                .map(ChatMessage::getSenderId)
                .map(chatProperties.getAppBotId()::equals)
                .orElse(false);
    }

    private ChatMessage acknowledgeUserMessage(MessageData incomingUserMessageData) {
        ChatMessage botChatMessage = ChatMessage.builder()
                .conversationId(incomingUserMessageData.getConversation().getId())
                .senderId(chatProperties.getAppBotId())
                .type(ChatMessage.Type.USER)
                .text("Chat bot is typing...")
                .custom(Map.of("chatBotProcessing", "true", "onBehalfUserMessage", "true"))
                .idempotencyKey("bot-ack-" + incomingUserMessageData.getMessage().getId())
                .build();
        return chatMessageApiService.send(botChatMessage);
    }

    private void processUserMessage(MessageData incomingUserMessageData, ChatMessage botAckChatMessage) {
        ChatMessage userMessage = incomingUserMessageData.getMessage();
        String chatBotAnswer = chatBotResponder.agenticHandling(userMessage.getConversationId(), userMessage.getText());

        ChatMessage chatBotAnswerMessage = ChatMessage.builder()
                .conversationId(botAckChatMessage.getConversationId())
                .id(botAckChatMessage.getId())
                .senderId(chatProperties.getAppBotId())
                .type(ChatMessage.Type.USER)
                .text(chatBotAnswer)
                .custom(Map.of("chatBotProcessing", "false", "onBehalfUserMessage", "true"))
                .idempotencyKey("bot-ack-" + botAckChatMessage.getId())
                .build();

        chatMessageApiService.update(chatBotAnswerMessage);
    }

}
