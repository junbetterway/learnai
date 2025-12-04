package com.junbetterway.learnai.chat.model;

import lombok.Builder;
import lombok.Data;

/**
 * @author junbetterway
 */
@Data
@Builder
public class ChatMemoryId {
    private String conversationId;
    private String userId;
}
