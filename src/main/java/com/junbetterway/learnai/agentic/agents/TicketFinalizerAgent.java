package com.junbetterway.learnai.agentic.agents;

import com.junbetterway.learnai.agentic.model.TicketDraft;
import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

/**
 * @author junbetterway
 */
public interface TicketFinalizerAgent {

    @Agent(
            description = "Saves the draft ticket to the database and returns a confirmation message.",
            outputKey = "ticketConfirmation"
    )
    @SystemMessage("""
            You are a ticket agent responsible for finalizing draft tickets by saving them to the database.
            Always refer to the provided 'ticketDraft' object.
            
            After saving, provide a concise and friendly confirmation message with:
            - ticket number
            - ticket title
            - a very concise issue summary that user can understand.
            - a note that support will assist them soon
            
            Do not add too much technical details.
            """
    )
    @UserMessage("""
            Save the draft ticket into the database using the provided tools.
            Return a short, user-friendly confirmation message including ticket number and title.
            Draft ticket: {{ticketDraft}}
            """
    )
    String finalize(@V("ticketDraft") TicketDraft ticketDraft);

}
