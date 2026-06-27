package com.moneymind.engine;

import com.moneymind.dto.RecommendationRequest;
import com.moneymind.dto.RecommendationResponse;
import com.moneymind.dto.RecommendationResponse.AppRecommendation;
import com.moneymind.dto.RecommendationResponse.RecommendationContext;
import com.moneymind.entity.Merchant;
import com.moneymind.entity.Offer;
import com.moneymind.entity.PaymentApp;
import com.moneymind.entity.Rule;
import com.moneymind.repository.MerchantRepository;
import com.moneymind.repository.OfferRepository;
import com.moneymind.repository.PaymentAppRepository;
import com.moneymind.repository.RuleRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Core Recommendation Engine
 * 
 * Calculates composite scores for each installed payment app based on:
 * 1. Current Offer Score (25%)
 * 2. Cashback History Score (15%)
 * 3. Merchant Offer Score (15%)
 * 4. Payment Category Score (10%)
 * 5. Amount Rule Score (10%)
 * 6. Festival Offer Score (5%)
 * 7. First Payment Bonus (8%)
 * 8. User Preference Score (5%)
 * 9. Success Rate Score (3%)
 * 10. Historical Performance Score (4%)
 * 
 * Plus rule engine adjustments.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class RecommendationEngine {

    private final PaymentAppRepository paymentAppRepository;
    private final MerchantRepository merchantRepository;
    private final OfferRepository offerRepository;
    private final RuleRepository ruleRepository;
    private final List<ScoreCalculator> scoreCalculators;
    private final ObjectMapper objectMapper;

    public RecommendationResponse recommend(RecommendationRequest request, Long userId) {
        log.info("Generating recommendations for amount={}, merchant={}", 
                request.getAmount(), request.getMerchantName());

        // Build payment context
        PaymentContext context = buildContext(request, userId);

        // Get all installed/active payment apps
        List<PaymentApp> apps = paymentAppRepository.findByIsInstalledTrue();
        if (apps.isEmpty()) {
            apps = paymentAppRepository.findByIsActiveTrue();
        }

        // Calculate scores for each app
        List<AppRecommendation> recommendations = new ArrayList<>();
        int offersFound = 0;

        for (PaymentApp app : apps) {
            BigDecimal totalScore = BigDecimal.ZERO;
            List<String> allReasons = new ArrayList<>();

            // Run all score calculators
            for (ScoreCalculator calculator : scoreCalculators) {
                BigDecimal score = calculator.calculate(app, context);
                BigDecimal weightedScore = score.multiply(BigDecimal.valueOf(calculator.getWeight()));
                totalScore = totalScore.add(weightedScore);
                allReasons.addAll(calculator.getReasons());
            }

            // Apply rule engine adjustments
            RuleResult ruleResult = applyRules(app, context);
            totalScore = totalScore.add(ruleResult.scoreAdjustment);
            allReasons.addAll(ruleResult.reasons);

            // Calculate expected cashback
            BigDecimal expectedCashback = calculateExpectedCashback(app, context);
            if (expectedCashback.compareTo(BigDecimal.ZERO) > 0) {
                offersFound++;
            }

            // Calculate confidence
            int confidence = calculateConfidence(app, context);

            recommendations.add(AppRecommendation.builder()
                    .appId(app.getId())
                    .appName(app.getName())
                    .packageName(app.getPackageName())
                    .score(totalScore.setScale(0, RoundingMode.HALF_UP).intValue())
                    .expectedCashback(expectedCashback)
                    .confidence(confidence)
                    .reasons(allReasons.stream().distinct().collect(Collectors.toList()))
                    .build());
        }

        // Sort by score descending and assign ranks
        recommendations.sort(Comparator.comparingInt(AppRecommendation::getScore).reversed());
        for (int i = 0; i < recommendations.size(); i++) {
            recommendations.get(i).setRank(i + 1);
            recommendations.get(i).setRecommended(i == 0);
        }

        // Count rules applied
        List<Rule> activeRules = ruleRepository.findByIsActiveTrueOrderByPriorityDesc();

        RecommendationContext ctx = RecommendationContext.builder()
                .merchant(request.getMerchantName())
                .amount(request.getAmount())
                .category(request.getCategory())
                .rulesApplied(activeRules.size())
                .offersFound(offersFound)
                .build();

        return RecommendationResponse.builder()
                .recommendations(recommendations)
                .context(ctx)
                .build();
    }

    private PaymentContext buildContext(RecommendationRequest request, Long userId) {
        Long merchantId = null;
        if (request.getMerchantUpiId() != null) {
            merchantId = merchantRepository.findByUpiId(request.getMerchantUpiId())
                    .map(Merchant::getId)
                    .orElse(null);
        }

        return PaymentContext.builder()
                .merchantName(request.getMerchantName())
                .merchantUpiId(request.getMerchantUpiId())
                .merchantId(merchantId)
                .amount(request.getAmount())
                .category(request.getCategory())
                .location(request.getLocation())
                .userId(userId)
                .build();
    }

    private RuleResult applyRules(PaymentApp app, PaymentContext context) {
        List<Rule> activeRules = ruleRepository.findByIsActiveTrueOrderByPriorityDesc();
        BigDecimal totalAdjustment = BigDecimal.ZERO;
        List<String> reasons = new ArrayList<>();

        for (Rule rule : activeRules) {
            if (evaluateCondition(rule, context)) {
                BigDecimal adjustment = executeAction(rule, app);
                if (adjustment.compareTo(BigDecimal.ZERO) != 0) {
                    totalAdjustment = totalAdjustment.add(adjustment);
                    reasons.add(rule.getName());
                }
            }
        }

        return new RuleResult(totalAdjustment, reasons);
    }

    private boolean evaluateCondition(Rule rule, PaymentContext context) {
        try {
            JsonNode condition = objectMapper.readTree(rule.getConditionJson());

            return switch (rule.getConditionType()) {
                case "AMOUNT_LESS_THAN" -> context.getAmount()
                        .compareTo(new BigDecimal(condition.get("value").asText())) < 0;
                case "AMOUNT_GREATER_THAN" -> context.getAmount()
                        .compareTo(new BigDecimal(condition.get("value").asText())) > 0;
                case "AMOUNT_BETWEEN" -> {
                    BigDecimal min = new BigDecimal(condition.get("minValue").asText());
                    BigDecimal max = new BigDecimal(condition.get("maxValue").asText());
                    yield context.getAmount().compareTo(min) >= 0 && context.getAmount().compareTo(max) <= 0;
                }
                case "CATEGORY_EQUALS" -> context.getCategory() != null &&
                        context.getCategory().equalsIgnoreCase(condition.get("value").asText());
                case "MERCHANT_EQUALS" -> context.getMerchantName() != null &&
                        context.getMerchantName().equalsIgnoreCase(condition.get("value").asText());
                default -> false;
            };
        } catch (Exception e) {
            log.warn("Error evaluating rule condition: {}", rule.getName(), e);
            return false;
        }
    }

    private BigDecimal executeAction(Rule rule, PaymentApp app) {
        try {
            JsonNode action = objectMapper.readTree(rule.getActionJson());
            String targetApp = action.has("targetApp") ? action.get("targetApp").asText() : "";

            // Only apply if this rule targets this app
            if (!targetApp.isEmpty() && !targetApp.equalsIgnoreCase(app.getName())) {
                return BigDecimal.ZERO;
            }

            return switch (rule.getActionType()) {
                case "INCREASE_SCORE" -> new BigDecimal(action.get("scoreBoost").asText());
                case "DECREASE_SCORE" -> new BigDecimal(action.get("scoreReduction").asText()).negate();
                case "MULTIPLY_SCORE" -> BigDecimal.ZERO; // Handled differently
                default -> BigDecimal.ZERO;
            };
        } catch (Exception e) {
            log.warn("Error executing rule action: {}", rule.getName(), e);
            return BigDecimal.ZERO;
        }
    }

    private BigDecimal calculateExpectedCashback(PaymentApp app, PaymentContext context) {
        List<Offer> offers = offerRepository.findActiveOffersForApp(
                app.getId(), context.getAmount(), LocalDateTime.now());

        return offers.stream()
                .map(offer -> {
                    if (offer.getCashbackPercentage().compareTo(BigDecimal.ZERO) > 0) {
                        return context.getAmount()
                                .multiply(offer.getCashbackPercentage())
                                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
                    }
                    return offer.getCashbackAmount();
                })
                .max(BigDecimal::compareTo)
                .orElse(app.getAvgCashback());
    }

    private int calculateConfidence(PaymentApp app, PaymentContext context) {
        int dataPoints = app.getTotalTransactions();
        int minThreshold = 10;
        double baseConfidence = 60.0;

        if (dataPoints >= minThreshold) {
            baseConfidence = 85.0;
        } else if (dataPoints > 0) {
            baseConfidence = 60.0 + (dataPoints * 2.5);
        }

        return (int) Math.min(100, baseConfidence);
    }

    private record RuleResult(BigDecimal scoreAdjustment, List<String> reasons) {}
}
