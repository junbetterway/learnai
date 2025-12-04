package com.junbetterway.learnai.mapper;

import com.junbetterway.learnai.dto.TradeDTO;
import com.junbetterway.learnai.model.Trade;
import org.mapstruct.Mapper;

/**
 * @author junbetterway
 */
@Mapper(componentModel = "spring")
public interface TradeMapper {
    TradeDTO asDTO(Trade trade);
}
