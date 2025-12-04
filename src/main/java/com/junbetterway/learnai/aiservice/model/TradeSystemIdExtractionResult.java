package com.junbetterway.learnai.aiservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;

/**
 * @author junbetterway
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TradeSystemIdExtractionResult {
    private String tradeSystemId;
    private String promptMessage;

    public boolean isSuccessful() {
        return StringUtils.isNotBlank(tradeSystemId);
    }
}
