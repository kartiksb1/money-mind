package com.moneymind.engine.calculators;

import com.moneymind.engine.PaymentContext;
import com.moneymind.engine.ScoreCalculator;
import com.moneymind.entity.PaymentApp;
import com.moneymind.repository.PaymentAppRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class CashbackHistoryCalculator implements ScoreCalculator {

    private final PaymentAppRepository paymentAppRepository;
    private final List<String> reasons = new ArrayList<>();

    @Override
    public BigDecimal calculate(PaymentApp app, PaymentContext context) {
        reasons.clear();

        if (app.getAvgCashback().compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }

        // Find max avg cashback across all apps for normalization
        List<PaymentApp> allApps = paymentAppRepository.findByIsInstalledTrue();
        BigDecimal maxAvg = allApps.stream()
                .map(PaymentApp::getAvgCashback)
                .max(BigDecimal::compareTo)
                .orElse(BigDecimal.ONE);

        if (maxAvg.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal score = app.getAvgCashback()
                .divide(maxAvg, 4, RoundingMode.HALF_UP)
                .multiply(new BigDecimal("100"));

        if (score.compareTo(new BigDecimal("70")) > 0) {
            reasons.add("Best Historical Performance (avg ₹" + app.getAvgCashback() + " cashback)");
        }

        return score.min(new BigDecimal("100"));
    }

    @Override
    public double getWeight() {
        return 0.15;
    }

    @Override
    public String getName() {
        return "Cashback History Score";
    }

    @Override
    public List<String> getReasons() {
        return new ArrayList<>(reasons);
    }
}
