package com.junbetterway.learnai.agentic.model;

import com.junbetterway.learnai.model.TicketSeverity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author junbetterway
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketDraft {
    private String title;
    private String description;
    private TicketSeverity severity;
}
