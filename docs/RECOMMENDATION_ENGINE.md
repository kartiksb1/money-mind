# MoneyMind - Recommendation Engine Documentation

## Overview

The Recommendation Engine is the core intelligence module of MoneyMind. It calculates a composite score for each installed payment app based on multiple weighted factors, then ranks them to recommend the optimal choice.

## Architecture

```
┌─────────────────────────────────────────────────────┐
│              Recommendation Engine                    │
├─────────────────────────────────────────────────────┤
│                                                      │
│  Input: PaymentContext                               │
│  ┌─────────────────────────────────────────────┐    │
│  │ merchant, amount, category, time, location  │    │
│  └──────────────────────┬──────────────────────┘    │
│                         │                            │
│  ┌──────────────────────▼──────────────────────┐    │
│  │         Score Calculator Pipeline            │    │
│  │                                              │    │
│  │  ┌────────────────────────────────────┐     │    │
│  │  │ 1. Current Offer Score             │     │    │
│  │  │ 2. Cashback History Score          │     │    │
│  │  │ 3. Merchant Offer Score            │     │    │
│  │  │ 4. Payment Category Score          │     │    │
│  │  │ 5. Amount Rule Score               │     │    │
│  │  │ 6. Festival Offer Score            │     │    │
│  │  │ 7. First Payment Bonus             │     │    │
│  │  │ 8. User Preference Score           │     │    │
│  │  │ 9. Success Rate Score              │     │    │
│  │  │ 10. Historical Performance Score   │     │    │
│  │  └────────────────────────────────────┘     │    │
│  │                                              │    │
│  └──────────────────────┬──────────────────────┘    │
│                         │                            │
│  ┌──────────────────────▼──────────────────────┐    │
│  │         Rule Engine Evaluation               │    │
│  │  (Apply configurable rules & adjustments)    │    │
│  └──────────────────────┬──────────────────────┘    │
│                         │                            │
│  ┌──────────────────────▼──────────────────────┐    │
│  │         Final Score & Ranking                │    │
│  └──────────────────────┬──────────────────────┘    │
│                         │                            │
│  Output: List<AppRecommendation>                     │
│  ┌─────────────────────────────────────────────┐    │
│  │ app, score, expectedCashback, confidence,   │    │
│  │ reasons[], rank                              │    │
│  └─────────────────────────────────────────────┘    │
│                                                      │
└─────────────────────────────────────────────────────┘
```

## Score Components

### 1. Current Offer Score (Weight: 25%)
Evaluates active offers for each payment app matching the current payment context.

```
Score = (cashback_amount / amount) * 100 * offer_confidence
```

### 2. Cashback History Score (Weight: 15%)
Based on historical cashback performance of each app.

```
Score = (app_avg_cashback / max_avg_cashback_across_apps) * 100
```

### 3. Merchant Offer Score (Weight: 15%)
Checks if the specific merchant has special offers with any app.

```
Score = merchant_specific_cashback_exists ? (cashback / amount) * 100 : 0
```

### 4. Payment Category Score (Weight: 10%)
Evaluates which app performs best for the payment category.

```
Score = category_cashback_rate[app][category] * 100
```

### 5. Amount Rule Score (Weight: 10%)
Applies amount-based rules (e.g., Slice for < ₹100).

```
Score = matching_amount_rules[app].priority_sum
```

### 6. Festival Offer Score (Weight: 5%)
Checks for active festival/seasonal offers.

```
Score = active_festival_offer ? festival_cashback_rate * 100 : 0
```

### 7. First Payment Bonus (Weight: 8%)
Identifies apps where user hasn't transacted yet (first-time bonus).

```
Score = never_used_app ? first_payment_bonus_value : 0
```

### 8. User Preference Score (Weight: 5%)
Based on explicit user preferences and manual rankings.

```
Score = user_preference_rank[app] * 10
```

### 9. Success Rate Score (Weight: 3%)
Historical payment success rate per app.

```
Score = (successful_txns / total_txns) * 100
```

### 10. Historical Performance Score (Weight: 4%)
Overall ROI and performance trends.

```
Score = (total_cashback_earned / total_amount_paid) * 100 * trend_multiplier
```

## Final Score Calculation

```
FinalScore = Σ (component_score[i] * weight[i]) + rule_adjustments
```

## Confidence Calculation

```
Confidence = min(100, (data_points / minimum_threshold) * base_confidence)
```

Where:
- `data_points` = number of historical transactions for context
- `minimum_threshold` = 10 transactions
- `base_confidence` = average offer confidence

## Recommendation Output

```json
{
  "recommendations": [
    {
      "rank": 1,
      "app": "super.money",
      "score": 94,
      "expectedCashback": 25.00,
      "confidence": 91,
      "reasons": [
        "First Payment Bonus",
        "Merchant Cashback Active",
        "Best Historical Performance"
      ]
    },
    {
      "rank": 2,
      "app": "Google Pay",
      "score": 72,
      "expectedCashback": 10.00,
      "confidence": 85,
      "reasons": [
        "High Success Rate",
        "Category Match"
      ]
    }
  ]
}
```

## Learning Mechanism

After each transaction:
1. Compare expected vs actual cashback
2. Update app performance metrics
3. Adjust confidence scores
4. Update merchant intelligence
5. Recalculate category preferences
6. Feed into ML model (future)

## Extensibility

- Add new score components by implementing `ScoreCalculator` interface
- Adjust weights via configuration (no recompilation)
- Add new rules via Rule Engine UI
- Plugin architecture for new payment apps
