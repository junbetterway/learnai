package com.junbetterway.learnai.aiservice;

import com.junbetterway.learnai.aiservice.model.TradeSystemIdExtractionResult;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

/**
 * @author junbetterway
 */
public interface TradeSystemIdExtractorAiService {

    @SystemMessage("""
            You are an assistant that can extract or detect trade system IDs from user messages.
            A trade system ID always starts with 'TRADE-' followed by year and sequence number. (e.g., TRADE-2025-00001)
            Always return a TradeSystemIdExtractionResult object with correct field types and do not invent fields.
                - tradeSystemId: the ID if found, otherwise blank text
                - promptMessage: blank if ID found, otherwise a message asking the user for the trade system ID
            """)
    @UserMessage("""
            Extract the trade system ID from the following user message:
            {{userMessage}}
            """)
    TradeSystemIdExtractionResult extract(@V("userMessage") String userMessage);

}
