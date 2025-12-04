package com.junbetterway.learnai.agentic.supervisor;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.V;

/**
 * @author junbetterway
 */
public interface TicketSupervisorAgent {

    @Agent(outputKey = "ticketConfirmation")
    String escalate(@V("tradeSystemId") String tradeSystemId);

}
