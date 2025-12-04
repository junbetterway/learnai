package com.junbetterway.learnai.agentic;

import com.junbetterway.learnai.agentic.agents.TicketDrafterAgent;
import com.junbetterway.learnai.agentic.agents.TicketFinalizerAgent;
import com.junbetterway.learnai.agentic.agents.TradeDiagnosticAgent;
import com.junbetterway.learnai.agentic.supervisor.TicketSupervisorAgent;
import com.junbetterway.learnai.tools.TicketDatabaseTool;
import com.junbetterway.learnai.tools.TradeDatabaseTool;
import com.junbetterway.learnai.tools.TradeLogsApiTool;
import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.model.chat.ChatModel;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

/**
 * @author junbetterway
 */
@Component
@Validated
@RequiredArgsConstructor
public class TicketEscalationService {

    private final ChatModel chatModel;
    private final TicketDatabaseTool ticketDatabaseTool;
    private final TradeDatabaseTool tradeDatabaseTool;
    private final TradeLogsApiTool tradeLogsApiTool;

    public String respond(@NotBlank String tradeSystemId) {
        // Non-AI agent to diagnose trade issues using internal tools - no LLMs involve
        TradeDiagnosticAgent tradeDiagnosticAgent = new TradeDiagnosticAgent(tradeDatabaseTool, tradeLogsApiTool);

        // AI agent #1 to draft ticket based on diagnostic results
        TicketDrafterAgent ticketDrafterAgent = AgenticServices.agentBuilder(TicketDrafterAgent.class)
                .chatModel(chatModel)
                .build();

        // AI agent #2 to finalize, save the ticket and return ticket confirmation summaryo
        TicketFinalizerAgent ticketFinalizerAgent = AgenticServices.agentBuilder(TicketFinalizerAgent.class)
                .chatModel(chatModel)
                .tools(ticketDatabaseTool)
                .build();

        TicketSupervisorAgent ticketSupervisorAgent = AgenticServices.sequenceBuilder(TicketSupervisorAgent.class)
                .subAgents(tradeDiagnosticAgent, ticketDrafterAgent, ticketFinalizerAgent)
                .build();

        return ticketSupervisorAgent.escalate(tradeSystemId);
    }

}
