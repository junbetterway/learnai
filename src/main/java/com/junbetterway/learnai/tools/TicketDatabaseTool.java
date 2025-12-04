package com.junbetterway.learnai.tools;

import com.junbetterway.learnai.agentic.model.TicketDraft;
import com.junbetterway.learnai.dto.TicketDTO;
import com.junbetterway.learnai.mapper.TicketMapper;
import com.junbetterway.learnai.service.TicketService;
import dev.langchain4j.agent.tool.Tool;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * @author junbetterway
 */
@Component
@RequiredArgsConstructor
public class TicketDatabaseTool {

    private final TicketMapper ticketMapper;
    private final TicketService ticketService;

    @Tool("Saves the provided draft ticket then return the saved ticket information.")
    public TicketDTO saveDraftTicket(TicketDraft ticketDraft) {
        return Optional.of(ticketDraft)
                .map(ticketMapper::finalizeTicket)
                .map(ticketService::save)
                .map(ticketMapper::asDTO)
                .orElse(null);
    }

}
