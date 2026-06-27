package com.moneymind.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardDto {
    private BigDecimal currentMonthSpending;
    private BigDecimal todaySpending;
    private BigDecimal cashbackEarned;
    private BigDecimal moneySaved;
    private int pendingReasons;
    private int totalTransactions;
    private String topRecommendedApp;
    private BigDecimal monthlyBudget;
    private double budgetUtilization;
    private List<TransactionDto> recentTransactions;
    private List<AiInsight> aiInsights;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AiInsight {
        private String message;
        private String type; // TIP, WARNING, ACHIEVEMENT, SUGGESTION
        private String icon;
    }
}
