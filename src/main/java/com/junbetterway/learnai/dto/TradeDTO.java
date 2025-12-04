package com.junbetterway.learnai.dto;

import com.junbetterway.learnai.model.TradeStatus;
import lombok.Data;

import java.math.BigDecimal;

/**
 * DTO model representing a trade.
 *
 * @author junbetterway
 */
@Data
public class TradeDTO {
    private String systemId;
    private BigDecimal price;
    private BigDecimal size;
    private TradeStatus status;
    private String errorDetails;
}
