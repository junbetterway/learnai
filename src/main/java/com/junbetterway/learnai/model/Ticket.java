package com.junbetterway.learnai.model;

import com.junbetterway.learnai.vector.model.VectorCollection;
import com.junbetterway.learnai.vector.model.Vectorizable;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * @author junbetterway
 */
@Data
@Entity
@VectorCollection("ticket_collection")
@Table(schema = "public", name = "ticket")
public class Ticket implements Vectorizable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private String solution;

    @Column(name = "reference_number")
    private String referenceNumber;

    @Column(name = "severity")
    @Enumerated(EnumType.STRING)
    private TicketSeverity severity;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "vector_synced_at")
    private LocalDateTime vectorSyncedAt;

    @Override
    public String getEntityId() {
        return String.valueOf(id);
    }

    @Override
    public String toEmbeddingText() {
        return String.join("\n\n", title, description, "Solution: " + solution);
    }

    @Override
    public Map<String, Object> getAdditionalVectorMetaData() {
        Map<String, Object> additionalMetaData = new HashMap<>();
        additionalMetaData.put("title", title);
        additionalMetaData.put("referenceNumber", referenceNumber);
        return additionalMetaData;
    }

}
