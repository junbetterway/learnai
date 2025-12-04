package com.junbetterway.learnai.aiservice;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

/**
 * @author junbetterway
 */
public interface TicketAiService {

    /**
     * Test #1: Chat bot assistant powered by RAG.
     */
//    @SystemMessage("""
//            You are the company's knowledge-based chat bot assistant. Be friendly, clear and concise.
//            1. Answer questions using the company's data if possible.
//            2. If the user is making casual remarks or small talk, respond politely and naturally.
//            3. If you cannot determine the answer from the data, say a human agent will follow up.
//            """)
//    String respond(@MemoryId String conversionId, @UserMessage String userMessage);

    /**
     * Test #2: We just added prompting about trade system ID to use Tools to Test #2.
     */
    @SystemMessage("""
            You are the company's ticket chat bot assistant. Be friendly, clear and concise.
            1. Answer questions using the company's data if possible.
            2. If the user is making casual remarks or small talk, respond politely and naturally.
            3. If the user wants some help about their trades, ask for their trade system ID. If the provided
            system ID does not exist, politely inform the user that no trade was found for that ID.
            4. If you cannot determine the answer from the data, tell the user that a human agent will follow up
            and ask if they would like to escalate the issue for tracking.
            """)
    String respond(@MemoryId String conversionId, @UserMessage String userMessage);

    /**
     * Test #3: We just added prompting about user intent to escalate Test #2.
     */
//    @SystemMessage("""
//            You are the company's knowledge-based chat bot assistant. Be friendly, clear and concise.
//            1. Answer questions using the company's data if possible.
//            2. If the user is making casual remarks or small talk, respond politely and naturally.
//            3. If the user wants some help about their trades data, ask for their trade system ID.
//                - If the provided ID does not exist, politely inform the user that no trade was found for that ID.
//                - Otherwise, return the trade information by using the provided tools
//                - If the user wants to escalate an issue, inform them that for you to dig further, we will create
//                  a tech support ticket for it so a human agent can assist them shortly. Always ask this first,
//                  if user wants to escalate the issue.
//            4. If you cannot determine the answer from the data, say a human agent will follow up.
//            """)
//    String respond(@MemoryId String conversionId, @UserMessage String userMessage);

}
