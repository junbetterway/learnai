package com.junbetterway.learnai.chat.webhook.model;

import com.junbetterway.learnai.chat.model.ChatConversation;
import com.junbetterway.learnai.chat.model.ChatMessage;
import com.junbetterway.learnai.chat.model.ChatUser;
import lombok.Data;

/**
 * @author junbetterway
 */
@Data
public class MessageData {
    private ChatUser sender;
    private ChatConversation conversation;
    private ChatMessage message;
}
