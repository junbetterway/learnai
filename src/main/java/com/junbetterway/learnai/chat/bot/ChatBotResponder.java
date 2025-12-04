package com.junbetterway.learnai.chat.bot;

import com.junbetterway.learnai.agentic.TicketEscalationService;
import com.junbetterway.learnai.aiservice.BasicAiService;
import com.junbetterway.learnai.aiservice.TicketAiService;
import com.junbetterway.learnai.aiservice.TradeSystemIdExtractorAiService;
import com.junbetterway.learnai.aiservice.UserIntentClassifier;
import com.junbetterway.learnai.aiservice.model.TradeSystemIdExtractionResult;
import com.junbetterway.learnai.aiservice.model.UserIntent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author junbetterway
 */
@Slf4j
@Component
@Transactional
@RequiredArgsConstructor
public class ChatBotResponder {

    private final BasicAiService basicAiService;
    private final TicketAiService ticketAiService;
    private final TicketEscalationService ticketEscalationService;
    private final TradeSystemIdExtractorAiService tradeSystemIdExtractorAiService;
    private final UserIntentClassifier userIntentClassifier;

    public String basicHandling(String conversionId, String userMessage) {
        return basicAiService.respond(conversionId, userMessage);
    }

    public String ragHandling(String conversionId, String userMessage) {
        return ticketAiService.respond(conversionId, userMessage);
    }

    public String agenticHandling(String conversionId, String userMessage) {
        UserIntent userIntent = userIntentClassifier.classify(conversionId, userMessage);
        return switch (userIntent) {
            case INFORMATION -> ticketAiService.respond(conversionId, userMessage);
            case ESCALATION -> handleEscalation(userMessage);
        };
    }

    private String handleEscalation(String userMessage) {
        TradeSystemIdExtractionResult result = tradeSystemIdExtractorAiService.extract(userMessage);
        if (result.isSuccessful()) {
            return ticketEscalationService.respond(result.getTradeSystemId());
        }

        return result.getPromptMessage();
    }

}
