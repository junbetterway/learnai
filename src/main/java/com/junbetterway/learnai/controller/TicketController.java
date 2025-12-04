package com.junbetterway.learnai.controller;

import com.junbetterway.learnai.dto.PageDTO;
import com.junbetterway.learnai.dto.TicketDTO;
import com.junbetterway.learnai.mapper.TicketMapper;
import com.junbetterway.learnai.model.Ticket;
import com.junbetterway.learnai.service.TicketService;
import com.junbetterway.learnai.vector.VectorService;
import com.junbetterway.learnai.vector.search.VectorSearchFilter;
import com.junbetterway.learnai.vector.search.VectorSearchResult;
import com.junbetterway.learnai.vector.search.VectorSearchResultEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author junbetterway
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/tickets")
public class TicketController {

    private final TicketMapper ticketMapper;
    private final TicketService ticketService;
    private final VectorService vectorService;

    @GetMapping
    public String findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model
    ) {
        PageDTO<TicketDTO> ticketPage = getTicketPage(page, size);
        model.addAttribute("ticketPage", ticketPage);
        model.addAttribute("pageSize", size);
        return "tickets/list";
    }

    @GetMapping("/fragment")
    public String findFragment(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model
    ) {
        PageDTO<TicketDTO> ticketPage = getTicketPage(page, size);
        model.addAttribute("ticketPage", ticketPage);
        return "tickets/list :: tickets-tbody";
    }

    @GetMapping("/search")
    public String search(@RequestParam(defaultValue = "") String query, Model model) {
        VectorSearchFilter filter = VectorSearchFilter.builder()
                .collectionName("ticket_collection")
                .maxResults(100)
                .minScore(0.7)
                .query(query)
                .build();

        Function<VectorSearchResult, Long> extractIdsResultMapper = result -> Long.valueOf(result.getEntityId());

        Function<List<Long>, Map<Long, Ticket>> fetchEntitiesByIdsMapper = ids -> ticketService.findAllByIds(ids).stream()
                .collect(Collectors.toMap(Ticket::getId, Function.identity()));

        List<TicketDTO> relevantTickets = vectorService.searchAndHydrate(filter, extractIdsResultMapper, fetchEntitiesByIdsMapper).stream()
                .map(VectorSearchResultEntity::entity)
                .map(ticketMapper::asDTO)
                .toList();

        PageDTO<TicketDTO> relevantTicketsPage = new PageDTO<>();
        relevantTicketsPage.setPage(0);
        relevantTicketsPage.setHasNext(false);
        relevantTicketsPage.setRows(relevantTickets);

        model.addAttribute("ticketPage", relevantTicketsPage);
        return "tickets/list";
    }

    @GetMapping("/{ticketId}")
    public String viewTicketDetails(@PathVariable Long ticketId, Model model) {
        TicketDTO ticket = ticketService.findById(ticketId)
                .map(ticketMapper::asDTO)
                .orElseThrow();
        model.addAttribute("ticket", ticket);
        return "tickets/ticket-details";
    }

    private PageDTO<TicketDTO> getTicketPage(int page, int size) {

        Page<Ticket> ticketsPage = ticketService.findAll(PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id")));
        List<TicketDTO> ticketDTOs = ticketMapper.asDTOList(ticketsPage.getContent());

        PageDTO<TicketDTO> wrapper = new PageDTO<>();
        wrapper.setPage(ticketsPage.getNumber());
        wrapper.setHasNext(ticketsPage.hasNext());
        wrapper.setRows(ticketDTOs);
        return wrapper;
    }

}
