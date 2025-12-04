package com.junbetterway.learnai.chat.webhook;

import jakarta.validation.constraints.NotBlank;

/**
 * @author junbetterway
 */
public record SaveWebhookEventCommand(@NotBlank String payload) {

}
