package com.junbetterway.learnai.mapper;

import com.junbetterway.learnai.agentic.model.TicketDraft;
import com.junbetterway.learnai.dto.TicketDTO;
import com.junbetterway.learnai.model.Ticket;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author junbetterway
 */
@Mapper(componentModel = "spring")
public interface TicketMapper {
    TicketDTO asDTO(Ticket ticket);
    List<TicketDTO> asDTOList(List<Ticket> tickets);
    Ticket finalizeTicket(TicketDraft ticketDraft);
}
