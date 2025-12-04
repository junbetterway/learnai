package com.junbetterway.learnai.chat.webhook.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author junbetterway
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class MessageSentEvent extends WebhookEvent<MessageData> {

    private MessageData data;

    @Override
    public String getType() {
        return Message.MESSAGE_SENT;
    }

}
