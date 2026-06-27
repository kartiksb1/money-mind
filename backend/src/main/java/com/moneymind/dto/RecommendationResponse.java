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
public class RecommendationResponse {
    private List<AppRecommendation> recommendations;
    private RecommendationContext context;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AppRecommendation {
        private int rank;
        private Long appId;
        private String appName;
        private String packageName;
        private int score;
        private BigDecimal expectedCashback;
        private int confidence;
        private List<String> reasons;
        private boolean isRecommended;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RecommendationContext {
        private String merchant;
        private BigDecimal amount;
        private String category;
        private int rulesApplied;
        private int offersFound;
    }
}
