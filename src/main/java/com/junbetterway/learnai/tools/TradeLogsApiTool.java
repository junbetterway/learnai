package com.junbetterway.learnai.tools;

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
public class TradeLogsApiTool {

    private final TradeMapper tradeMapper;
    private final TradeService tradeService;

    @Tool("Returns the error logs related to a trade using the provided trade system ID.")
    public String findLogsBySystemId(String tradeSystemId) {
        // TODO @junbetterway 12/04/25 Implement log retrieval from external API
        return """
            {
                "2025-12-05 10:00:00 ERROR Booking trade with system ID '%s' failed due to API failure.",
                "2025-12-05 10:00:02 ERROR Trade execution failed: API error. Please contact the third-party provider.",
                "2025-12-05 10:00:04 ERROR Trade execution exceeded time limit and timed out. Process halted."
            }
            """.formatted(tradeSystemId);
    }

}
