package com.moneymind.engine.calculators;

import com.moneymind.engine.PaymentContext;
import com.moneymind.engine.ScoreCalculator;
import com.moneymind.entity.PaymentApp;
import com.moneymind.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class FirstPaymentBonusCalculator implements ScoreCalculator {

    private final TransactionRepository transactionRepository;
    private final List<String> reasons = new ArrayList<>();

    @Override
    public BigDecimal calculate(PaymentApp app, PaymentContext context) {
        reasons.clear();

        if (context.getUserId() == null) {
            return BigDecimal.ZERO;
        }

        Long txnCount = transactionRepository.countByUserAndApp(context.getUserId(), app.getId());

        if (txnCount == 0) {
            reasons.add("First Payment Bonus (never used " + app.getName() + ")");
            return new BigDecimal("85"); // High score for first-time usage opportunity
        }

        return BigDecimal.ZERO;
    }

    @Override
    public double getWeight() {
        return 0.08;
    }

    @Override
    public String getName() {
        return "First Payment Bonus";
    }

    @Override
    public List<String> getReasons() {
        return new ArrayList<>(reasons);
    }
}
