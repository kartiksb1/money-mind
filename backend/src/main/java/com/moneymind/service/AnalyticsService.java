package com.moneymind.service;

import com.moneymind.dto.DashboardDto;
import com.moneymind.dto.TransactionDto;
import com.moneymind.entity.PaymentApp;
import com.moneymind.entity.Transaction;
import com.moneymind.entity.User;
import com.moneymind.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final TransactionRepository transactionRepository;
    private final PaymentAppRepository paymentAppRepository;

    public DashboardDto getDashboard(User user) {
        LocalDateTime monthStart = LocalDate.now().withDayOfMonth(1).atStartOfDay();
        LocalDateTime todayStart = LocalDate.now().atStartOfDay();
        LocalDateTime now = LocalDateTime.now();

        BigDecimal monthSpending = transactionRepository.sumAmountByPeriod(user.getId(), monthStart, now);
        BigDecimal todaySpending = transactionRepository.sumAmountByPeriod(user.getId(), todayStart, now);
        BigDecimal cashbackEarned = transactionRepository.sumCashbackByPeriod(user.getId(), monthStart, now);

        List<Transaction> pendingReasons = transactionRepository.findPendingReasons(user.getId());

        // Get recent transactions
        List<Transaction> recent = transactionRepository.findRecentTransactions(user.getId(), todayStart.minusDays(7));
        List<TransactionDto> recentDtos = recent.stream()
                .limit(5)
                .map(this::mapToDto)
                .collect(Collectors.toList());

        // Find top recommended app
        List<PaymentApp> apps = paymentAppRepository.findByIsInstalledTrue();
        String topApp = apps.stream()
                .max(Comparator.comparing(PaymentApp::getAvgCashback))
                .map(PaymentApp::getName)
                .orElse("None");

        // Calculate money saved (sum of expected cashback from recommendations followed)
        BigDecimal expectedTotal = transactionRepository.sumCashbackByPeriod(user.getId(), monthStart, now);
        BigDecimal moneySaved = expectedTotal.multiply(new BigDecimal("1.2")); // Estimated savings

        // Budget utilization
        BigDecimal budget = user.getMonthlyBudget();
        double utilization = budget.compareTo(BigDecimal.ZERO) > 0
                ? monthSpending.divide(budget, 4, RoundingMode.HALF_UP).doubleValue() * 100
                : 0;

        // AI Insights
        List<DashboardDto.AiInsight> insights = generateInsights(user, monthSpending, cashbackEarned, apps);

        return DashboardDto.builder()
                .currentMonthSpending(monthSpending)
                .todaySpending(todaySpending)
                .cashbackEarned(cashbackEarned)
                .moneySaved(moneySaved)
                .pendingReasons(pendingReasons.size())
                .totalTransactions(recent.size())
                .topRecommendedApp(topApp)
                .monthlyBudget(budget)
                .budgetUtilization(utilization)
                .recentTransactions(recentDtos)
                .aiInsights(insights)
                .build();
    }

    public List<Object[]> getCategoryDistribution(Long userId, String period) {
        LocalDateTime startDate = getStartDate(period);
        return transactionRepository.getCategoryDistribution(userId, startDate);
    }

    private List<DashboardDto.AiInsight> generateInsights(User user, BigDecimal monthSpending,
                                                           BigDecimal cashbackEarned, List<PaymentApp> apps) {
        List<DashboardDto.AiInsight> insights = new ArrayList<>();

        // Cashback achievement
        if (cashbackEarned.compareTo(new BigDecimal("500")) > 0) {
            insights.add(DashboardDto.AiInsight.builder()
                    .message("You earned ₹" + cashbackEarned + " cashback this month!")
                    .type("ACHIEVEMENT")
                    .icon("🎉")
                    .build());
        }

        // Best performing app
        apps.stream()
                .max(Comparator.comparing(PaymentApp::getTotalCashback))
                .ifPresent(app -> insights.add(DashboardDto.AiInsight.builder()
                        .message(app.getName() + " is your best performing app with ₹" + app.getTotalCashback() + " total cashback")
                        .type("TIP")
                        .icon("💡")
                        .build()));

        // Budget warning
        if (user.getMonthlyBudget().compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal ratio = monthSpending.divide(user.getMonthlyBudget(), 2, RoundingMode.HALF_UP);
            if (ratio.compareTo(new BigDecimal("0.8")) > 0) {
                insights.add(DashboardDto.AiInsight.builder()
                        .message("You've used " + ratio.multiply(new BigDecimal("100")).intValue() + "% of your monthly budget")
                        .type("WARNING")
                        .icon("⚠️")
                        .build());
            }
        }

        return insights;
    }

    private LocalDateTime getStartDate(String period) {
        return switch (period) {
            case "daily" -> LocalDate.now().atStartOfDay();
            case "weekly" -> LocalDate.now().minusWeeks(1).atStartOfDay();
            case "yearly" -> LocalDate.now().withDayOfYear(1).atStartOfDay();
            default -> LocalDate.now().withDayOfMonth(1).atStartOfDay(); // monthly
        };
    }

    private TransactionDto mapToDto(Transaction t) {
        return TransactionDto.builder()
                .id(t.getId())
                .merchantName(t.getMerchant() != null ? t.getMerchant().getName() : null)
                .paymentAppName(t.getPaymentApp() != null ? t.getPaymentApp().getName() : null)
                .amount(t.getAmount())
                .category(t.getCategory())
                .reason(t.getReason())
                .createdAt(t.getCreatedAt())
                .build();
    }
}
