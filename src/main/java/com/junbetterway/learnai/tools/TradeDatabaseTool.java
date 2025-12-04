package com.junbetterway.learnai.tools;

import com.junbetterway.learnai.dto.TradeDTO;
import com.junbetterway.learnai.mapper.TradeMapper;
import com.junbetterway.learnai.service.TradeService;
import dev.langchain4j.agent.tool.Tool;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * @author junbetterway
 */
@Component
@RequiredArgsConstructor
public class TradeDatabaseTool {

    private final TradeMapper tradeMapper;
    private final TradeService tradeService;

    @Tool("Returns the trade information from the database using the provided trade system ID.")
    public TradeDTO findTradeBySystemId(String tradeSystemId) {
        return tradeService.findBySystemId(tradeSystemId)
                .map(tradeMapper::asDTO)
                .orElse(null);
    }

}
