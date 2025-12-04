package com.junbetterway.learnai.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author junbetterway
 */
@Data
@Entity
@Table(schema = "public", name = "trade")
public class Trade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal price;
    private BigDecimal size;

    @Column(name = "system_id")
    private String systemId;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private TradeStatus status;

    @Column(name = "error_details")
    private String errorDetails;

}
