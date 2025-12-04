package com.junbetterway.learnai.service;

import com.junbetterway.learnai.model.Ticket;
import com.junbetterway.learnai.repository.TicketRepository;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * @author junbetterway
 */
@Service
@Validated
@Transactional
@RequiredArgsConstructor
public class TicketService {

    private static final String REFERENCE_NUMBER_FORMAT = "ETS%s-%04d";

    private final TicketRepository ticketRepository;

    public Ticket save(Ticket ticket) {
        Ticket savedTicket = ticketRepository.save(ticket);

        if (StringUtils.isBlank(savedTicket.getReferenceNumber())) {
            String referenceNumber = String.format(REFERENCE_NUMBER_FORMAT, LocalDate.now().getYear(), savedTicket.getId());
            savedTicket.setReferenceNumber(referenceNumber);
            return ticketRepository.save(savedTicket);
        }

        return savedTicket;
    }

    public Optional<Ticket> findById(@NotNull @Positive Long id) {
        return ticketRepository.findById(id);
    }

    public Page<Ticket> findAll(Pageable pageable) {
        return ticketRepository.findAll(pageable);
    }

    public List<Ticket> findAllPendingVectorSync(Pageable pageable) {
        return ticketRepository.findAllPendingVectorSync(pageable);
    }

    public List<Ticket> findAllByIds(@NotEmpty List<@NotNull Long> ids) {
        return ticketRepository.findAllById(ids);
    }

}
