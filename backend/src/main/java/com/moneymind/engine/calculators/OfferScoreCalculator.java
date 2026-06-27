package com.moneymind.engine.calculators;

import com.moneymind.engine.PaymentContext;
import com.moneymind.engine.ScoreCalculator;
import com.moneymind.entity.Offer;
import com.moneymind.entity.PaymentApp;
import com.moneymind.repository.OfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class OfferScoreCalculator implements ScoreCalculator {

    private final OfferRepository offerRepository;
    private final List<String> reasons = new ArrayList<>();

    @Override
    public BigDecimal calculate(PaymentApp app, PaymentContext context) {
        reasons.clear();

        List<Offer> offers = offerRepository.findActiveOffersForApp(
                app.getId(), context.getAmount(), LocalDateTime.now());

        if (offers.isEmpty()) {
            return BigDecimal.ZERO;
        }

        // Find the best offer for this app
        BigDecimal bestScore = BigDecimal.ZERO;
        for (Offer offer : offers) {
            BigDecimal cashback = offer.getCashbackAmount();
            if (offer.getCashbackPercentage().compareTo(BigDecimal.ZERO) > 0) {
                cashback = context.getAmount()
                        .multiply(offer.getCashbackPercentage())
                        .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
            }

            BigDecimal score = cashback.divide(context.getAmount(), 4, RoundingMode.HALF_UP)
                    .multiply(new BigDecimal("100"))
                    .multiply(offer.getConfidence().divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP));

            if (score.compareTo(bestScore) > 0) {
                bestScore = score;
                reasons.add("Active offer: " + offer.getName() + " (₹" + cashback + " cashback)");
            }
        }

        return bestScore.min(new BigDecimal("100"));
    }

    @Override
    public double getWeight() {
        return 0.25;
    }

    @Override
    public String getName() {
        return "Current Offer Score";
    }

    @Override
    public List<String> getReasons() {
        return new ArrayList<>(reasons);
    }
}
