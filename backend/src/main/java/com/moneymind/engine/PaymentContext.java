package com.moneymind.engine;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Encapsulates all contextual information about a payment
 * that the recommendation engine uses for scoring.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentContext {
    private String merchantName;
    private String merchantUpiId;
    private Long merchantId;
    private BigDecimal amount;
    private String category;
    private String location;
    private Long userId;
}
