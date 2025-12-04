package com.junbetterway.learnai.repository;

import com.junbetterway.learnai.model.Trade;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.validation.annotation.Validated;

import java.util.Optional;

/**
 * @author junbetterway
 */
@Validated
public interface TradeRepository extends JpaRepository<Trade, Long> {

    Optional<Trade> findBySystemId(@NotBlank String systemId);

}
