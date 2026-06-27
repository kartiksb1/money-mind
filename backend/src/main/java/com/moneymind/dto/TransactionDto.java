package com.moneymind.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDto {
    private Long id;
    private Long merchantId;
    private String merchantName;
    private Long paymentAppId;
    private String paymentAppName;
    private BigDecimal amount;
    private String status;
    private BigDecimal expectedCashback;
    private BigDecimal actualCashback;
    private String category;
    private String reason;
    private String notes;
    private String tags;
    private String location;
    private String screenshotUrl;
    private String paymentReference;
    private String upiId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
