package com.moneymind.engine.calculators;

import com.moneymind.engine.PaymentContext;
import com.moneymind.engine.ScoreCalculator;
import com.moneymind.entity.PaymentApp;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class SuccessRateCalculator implements ScoreCalculator {

    private final List<String> reasons = new ArrayList<>();

    @Override
    public BigDecimal calculate(PaymentApp app, PaymentContext context) {
        reasons.clear();

        BigDecimal successRate = app.getSuccessRate();
        if (successRate.compareTo(new BigDecimal("95")) > 0) {
            reasons.add("High Success Rate (" + successRate + "%)");
        }

        return successRate;
    }

    @Override
    public double getWeight() {
        return 0.03;
    }

    @Override
    public String getName() {
        return "Success Rate Score";
    }

    @Override
    public List<String> getReasons() {
        return new ArrayList<>(reasons);
    }
}
