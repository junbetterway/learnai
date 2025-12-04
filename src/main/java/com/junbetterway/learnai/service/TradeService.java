package com.junbetterway.learnai.service;

import com.junbetterway.learnai.model.Trade;
import com.junbetterway.learnai.repository.TradeRepository;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.Optional;

/**
 * @author junbetterway
 */
@Service
@Validated
@Transactional
@RequiredArgsConstructor
public class TradeService {

    private final TradeRepository tradeRepository;

    public Optional<Trade> findBySystemId(@NotBlank String systemId) {
        return tradeRepository.findBySystemId(systemId);
    }

}
