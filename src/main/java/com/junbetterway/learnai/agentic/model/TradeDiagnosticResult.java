package com.junbetterway.learnai.agentic.model;

import com.junbetterway.learnai.model.TradeStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author junbetterway
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TradeDiagnosticResult {
    private String tradeSystemId;
    private TradeStatus tradeStatus;
    private String databaseErrorDetails;
    private String logErrorDetails;
}
