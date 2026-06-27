# MoneyMind - Rule Engine Documentation

## Overview

The Rule Engine provides a configurable, no-code way to define recommendation rules. Rules are stored in the database and evaluated at runtime without requiring app recompilation.

## Rule Structure

```json
{
  "id": 1,
  "name": "Small Payments Prefer Slice",
  "description": "For amounts less than ₹100, prefer Slice",
  "condition": {
    "type": "AMOUNT_LESS_THAN",
    "field": "amount",
    "operator": "LESS_THAN",
    "value": 100
  },
  "action": {
    "type": "INCREASE_SCORE",
    "targetApp": "Slice",
    "scoreBoost": 20,
    "reason": "Best for small payments"
  },
  "priority": 10,
  "isActive": true
}
```

## Condition Types

| Type | Description | Fields |
|------|-------------|--------|
| AMOUNT_LESS_THAN | Amount below threshold | value |
| AMOUNT_GREATER_THAN | Amount above threshold | value |
| AMOUNT_BETWEEN | Amount in range | minValue, maxValue |
| CATEGORY_EQUALS | Payment category match | category |
| MERCHANT_EQUALS | Specific merchant | merchantName |
| FIRST_PAYMENT | Never used this app | targetApp |
| TIME_BETWEEN | Time of day | startTime, endTime |
| DAY_OF_WEEK | Specific day | dayOfWeek |
| FESTIVAL_ACTIVE | Festival offer active | festivalName |
| APP_NOT_USED_DAYS | App not used in X days | days |
| CONSECUTIVE_PAYMENTS | X consecutive payments | count, app |
| MONTHLY_SPEND_ABOVE | Monthly spend threshold | value |

## Action Types

| Type | Description | Fields |
|------|-------------|--------|
| INCREASE_SCORE | Boost app score | targetApp, scoreBoost |
| DECREASE_SCORE | Reduce app score | targetApp, scoreReduction |
| SET_PREFERRED | Set as preferred | targetApp |
| ADD_REASON | Add recommendation reason | reason |
| BLOCK_APP | Temporarily block app | targetApp, duration |
| MULTIPLY_SCORE | Multiply existing score | targetApp, multiplier |

## Composite Conditions

Rules support AND/OR logic:

```json
{
  "condition": {
    "type": "AND",
    "conditions": [
      {
        "type": "CATEGORY_EQUALS",
        "value": "Recharge"
      },
      {
        "type": "AMOUNT_LESS_THAN",
        "value": 500
      }
    ]
  }
}
```

## Pre-configured Rules

### Rule 1: Small Payments
```
IF amount < ₹100 → Prefer Slice (+20 score)
```

### Rule 2: First Payment Bonus
```
IF first_payment on super.money → Increase score (+30)
```

### Rule 3: Merchant Cashback
```
IF merchant has Paytm cashback → Increase Paytm score (+25)
```

### Rule 4: Recharge
```
IF category = Recharge → Increase BHIM (+15), Increase Paytm (+15)
```

### Rule 5: Movie Tickets
```
IF category = Movie Tickets → Increase Paytm (+20)
```

### Rule 6: Flights
```
IF category = Flights → Increase Paytm (+15)
```

### Rule 7: Festival Offers
```
IF festival_offer_active → Increase related app (+25)
```

### Rule 8: Large Payments
```
IF amount > ₹5000 → Prefer Google Pay (+15)
```

### Rule 9: Food Category
```
IF category = Food → Check Swiggy/Zomato offers
```

### Rule 10: Fuel
```
IF category = Fuel → Prefer super.money (+10)
```

## Rule Evaluation Pipeline

```
1. Fetch all active rules (sorted by priority)
2. For each rule:
   a. Evaluate condition against PaymentContext
   b. If condition matches:
      - Execute action
      - Log rule application
      - Continue to next rule
3. Return accumulated score adjustments
```

## Rule Priority

- Higher priority rules are evaluated first
- Multiple rules can apply to the same payment
- Score adjustments are additive
- No short-circuiting (all matching rules apply)

## Rule Management API

| Endpoint | Method | Description |
|----------|--------|-------------|
| /api/rules | GET | List all rules |
| /api/rules | POST | Create new rule |
| /api/rules/{id} | PUT | Update rule |
| /api/rules/{id} | DELETE | Delete rule |
| /api/rules/{id}/toggle | PATCH | Enable/disable rule |
| /api/rules/evaluate | POST | Test rule against context |

## Adding New Rules (No Code)

Users can add rules from the app UI:
1. Navigate to Settings → Rules
2. Tap "Add Rule"
3. Select condition type
4. Configure condition parameters
5. Select action type
6. Configure action parameters
7. Set priority
8. Save and activate

No app update or recompilation required.
