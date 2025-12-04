package com.junbetterway.learnai.aiservice;

import com.junbetterway.learnai.aiservice.model.UserIntent;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

/**
 * @author junbetterway
 */
public interface UserIntentClassifier {

    @SystemMessage("""
            You are a specialist that identifies the user intent from the given chat messages.
            Classify the user message (or list of user messages) into one of these intents:
            - INFORMATION: it only wants an explanation, answer or general question
            - ESCALATION: it explicitly asks for immediate assistance, a fix, or escalation.
            
            Consider this scenarios:
            - Trigger phrases for ESCALATION include (but are not limited to): "please fix", "please escalate"
            - If a trade system ID is present, classify it using the previous messages in chat memory
              to determine if it is an ESCALATION prior to providing the trade system ID.
            
            If the message(s) does not explicitly request assistance, classify it as INFORMATION.
            Respond only with 'INFORMATION' or 'ESCALATION'.
            """
    )
    UserIntent classify(@MemoryId String conversionId, @UserMessage String message);

}
