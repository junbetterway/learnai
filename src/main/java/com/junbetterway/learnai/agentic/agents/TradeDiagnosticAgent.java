package com.junbetterway.learnai.agentic.agents;

import com.junbetterway.learnai.agentic.model.TradeDiagnosticResult;
import com.junbetterway.learnai.dto.TradeDTO;
import com.junbetterway.learnai.tools.TradeDatabaseTool;
import com.junbetterway.learnai.tools.TradeLogsApiTool;
import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.V;
import lombok.RequiredArgsConstructor;

/**
 * An example of non-AI agent that uses tools to diagnose trade issues.
 *
 * @author junbetterway
 */
@RequiredArgsConstructor
public class TradeDiagnosticAgent {

    private final TradeDatabaseTool tradeDatabaseTool;
    private final TradeLogsApiTool tradeLogsApiTool;

    @Agent(
            description = "Diagnose a trade issue given trade system ID using database and API tools.",
            outputKey = "tradeDiagnosticResult"
    )
    public TradeDiagnosticResult diagnose(@V("tradeSystemId") String tradeSystemId) {
        TradeDTO affectedTrade = tradeDatabaseTool.findTradeBySystemId(tradeSystemId);
        String logErrorDetails = tradeLogsApiTool.findLogsBySystemId(tradeSystemId);

        return TradeDiagnosticResult.builder()
                .databaseErrorDetails(affectedTrade.getErrorDetails())
                .logErrorDetails(logErrorDetails)
                .tradeStatus(affectedTrade.getStatus())
                .tradeSystemId(tradeSystemId)
                .build();
    }

}
