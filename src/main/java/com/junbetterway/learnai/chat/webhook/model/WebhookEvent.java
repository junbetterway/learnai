package com.junbetterway.learnai.chat.webhook.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.UtilityClass;

/**
 * @author junbetterway
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = MessageSentEvent.class, name = WebhookEvent.Message.MESSAGE_SENT),
})
public abstract class WebhookEvent<T> {

    private String id;
    private Long createdAt;

    public abstract String getType();
    public abstract T getData();

    @UtilityClass
    public static class Message {
        public static final String MESSAGE_SENT = "message.sent";
    }

}
