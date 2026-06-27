package com.moneymind.engine;

import com.moneymind.entity.PaymentApp;

import java.math.BigDecimal;
import java.util.List;

/**
 * Strategy interface for individual score components.
 * Each implementation calculates one aspect of the recommendation score.
 */
public interface ScoreCalculator {

    /**
     * Calculate score for a specific payment app in the given context.
     * @return score between 0 and 100
     */
    BigDecimal calculate(PaymentApp app, PaymentContext context);

    /**
     * Weight of this score component (0.0 to 1.0, all weights should sum to 1.0)
     */
    double getWeight();

    /**
     * Name of this score component for logging/debugging
     */
    String getName();

    /**
     * Get reasons generated during calculation
     */
    List<String> getReasons();
}
