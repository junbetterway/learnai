package com.junbetterway.learnai.dto;

import com.junbetterway.learnai.model.TicketSeverity;
import lombok.Data;

/**
 * DTO model representing a support ticket.
 *
 * @author junbetterway
 */
@Data
public class TicketDTO {
    private Long id;
    private String referenceNumber;
    private String title;
    private String description;
    private TicketSeverity severity;
    private String solution;
}
