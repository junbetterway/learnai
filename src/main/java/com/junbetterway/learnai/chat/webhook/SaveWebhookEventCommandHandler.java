package com.junbetterway.learnai.chat.webhook;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.junbetterway.learnai.chat.webhook.model.WebhookEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author junbetterway
 */
@Component
@Transactional
@RequiredArgsConstructor
public class SaveWebhookEventCommandHandler {

    private final ApplicationEventPublisher eventPublisher;
    private final ObjectMapper objectMapper;

    @EventListener
    public void handler(SaveWebhookEventCommand command) throws JsonProcessingException {
        WebhookEvent<?> webhookEvent = objectMapper.readValue(command.payload(), WebhookEvent.class);
        // TODO @junbetterway 12/1/25 - persist to DB before publishing event
        eventPublisher.publishEvent(webhookEvent);
    }

}
