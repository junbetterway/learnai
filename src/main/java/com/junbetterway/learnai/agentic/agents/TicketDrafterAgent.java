package com.junbetterway.learnai.agentic.agents;

import com.junbetterway.learnai.agentic.model.TicketDraft;
import com.junbetterway.learnai.agentic.model.TradeDiagnosticResult;
import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

/**
 * @author junbetterway
 */
public interface TicketDrafterAgent {

    @Agent(
            description = "Summarizes the diagnostic result then creates a draft ticket.",
            outputKey = "ticketDraft"
    )
    @SystemMessage("""
            You are an expert summarizer and draft ticketing agent.
            ALWAYS output a JSON object TicketDraft EXACTLY like this:
                        
            {
                "title": "<string>",
                "description": "<string>",
                "severity": "<LOW | MEDIUM | HIGH>"
            }
            
            Rules:
            - Do NOT invent fields.
            - Title should always summarize the important details from the diagnostic result:
                - Summarize the database error details and log error details, if present.
                - Otherwise, fallback to a generic trade failure with the trade system ID
                - Do NOT include literal labels like 'Database Error:' or 'Log Error:' in the title
            - Description must preserve line breaks and bullets:
                - Always include the trade system ID at the start
                - Include both database and log error details with appropriate labels for clarity, if present.
            - Severity must be uppercase: LOW, MEDIUM, HIGH.
                - Severity = HIGH if trade status is ERROR; otherwise MEDIUM.
            """
    )
    @UserMessage("""     
            Draft a support ticket based on the diagnostic result {{tradeDiagnosticResult}}.
            
            Requirements:
            - title: concise summary based on diagnostic result
            - description: formatted diagnostic details, preserve line breaks and bullets
            - severity: HIGH if trade status is ERROR, else MEDIUM
            """
    )
    TicketDraft createDraft(@V("tradeDiagnosticResult") TradeDiagnosticResult tradeDiagnosticResult);

}
