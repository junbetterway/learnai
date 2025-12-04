package com.junbetterway.learnai.api;

import com.junbetterway.learnai.chat.ChatAuthenticationService;
import com.junbetterway.learnai.chat.webhook.SaveWebhookEventCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * @author junbetterway
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/webhooks/chats")
public class ChatsWebhookApiController {

    private static final String HEADER_SIGNATURE = "X-TalkJS-Signature";
    private static final String HEADER_TIMESTAMP = "X-TalkJS-Timestamp";

    private final ApplicationEventPublisher eventPublisher;
    private final ChatAuthenticationService chatAuthenticationService;

    @PostMapping
    public ResponseEntity<Void> handleWebhookChatEvents(
            @RequestBody String payload,
            @RequestHeader(HEADER_SIGNATURE) String signatureHeader,
            @RequestHeader(HEADER_TIMESTAMP) Long timestampHeader
    ) {
        boolean isVerified = chatAuthenticationService.isAuthenticated(payload, signatureHeader, timestampHeader);

        if (isVerified) {
            eventPublisher.publishEvent(new SaveWebhookEventCommand(payload));
            return ResponseEntity.accepted()
                    .build();
        } else {
            log.warn("Unauthorized incoming webhook[payload={}, signature={}, timestamp={}]", payload, signatureHeader, timestampHeader);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .build();
        }
    }
    
}
