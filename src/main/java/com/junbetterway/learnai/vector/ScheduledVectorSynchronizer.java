package com.junbetterway.learnai.vector;

import com.junbetterway.learnai.model.Ticket;
import com.junbetterway.learnai.service.TicketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

/**
 * @author junbetterway
 */
@Slf4j
@Component
@RequiredArgsConstructor
@Profile("schedule-vectorization")
public class ScheduledVectorSynchronizer {

    private final TicketService ticketService;
    private final VectorService vectorService;

    @Scheduled(initialDelay = 1000, fixedRate = 3_600_000)
    public void syncPendingLoanIssues() {
        log.info("ScheduledVectorSynchronizer: Application is ready. Start vectorization on data...");
        List<Ticket> pendingTickets = ticketService.findAllPendingVectorSync(Pageable.ofSize(100));

        log.info("ScheduledVectorSynchronizer: Found pending data to be synced => count: {}", pendingTickets.size());
        pendingTickets.forEach(ticket -> {
            vectorService.save(ticket);
            ticket.setVectorSyncedAt(LocalDateTime.now(ZoneOffset.UTC));
            ticketService.save(ticket);
        });

        log.info("ScheduledVectorSynchronizer: Completed vectorization on data.");
    }

}
