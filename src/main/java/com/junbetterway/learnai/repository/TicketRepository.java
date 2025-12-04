package com.junbetterway.learnai.repository;

import com.junbetterway.learnai.model.Ticket;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.validation.annotation.Validated;

import java.util.List;

/**
 * @author junbetterway
 */
@Validated
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    @Query(value = "SELECT NEXTVAL('my_sequence_name')", nativeQuery = true)
    long getNextSequenceValue();

    @Query("""
       SELECT ticket
       FROM Ticket ticket
       WHERE ticket.vectorSyncedAt IS NULL
          OR ticket.vectorSyncedAt < ticket.updatedAt
       ORDER BY ticket.updatedAt ASC
       """)
    List<Ticket> findAllPendingVectorSync(Pageable pageable);

}
