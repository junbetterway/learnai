package com.junbetterway.learnai.aiservice;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

/**
 * @author junbetterway
 */
public interface BasicAiService {

    /**
     * Test #1: Basic bot assistant.
     */
    @SystemMessage("You are a bot assistant that helps users with their questions.")
    String respond(@MemoryId String conversationId,  @UserMessage String userMessage);

}
