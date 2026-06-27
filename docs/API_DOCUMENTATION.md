# MoneyMind - API Documentation

## Base URL
```
http://localhost:8080/api/v1
```

## Authentication

All endpoints (except `/auth/*`) require a Bearer token:
```
Authorization: Bearer <jwt_token>
```

---

## Auth Endpoints

### POST /auth/register
Register a new user.

**Request:**
```json
{
  "email": "user@example.com",
  "password": "securePassword123",
  "name": "Kartik"
}
```

**Response (201):**
```json
{
  "id": 1,
  "email": "user@example.com",
  "name": "Kartik",
  "token": "eyJhbGciOiJIUzI1NiIs...",
  "refreshToken": "eyJhbGciOiJIUzI1NiIs..."
}
```

### POST /auth/login
```json
{
  "email": "user@example.com",
  "password": "securePassword123"
}
```

### POST /auth/refresh
```json
{
  "refreshToken": "eyJhbGciOiJIUzI1NiIs..."
}
```

---

## Transaction Endpoints

### GET /transactions
List transactions with pagination and filters.

**Query Parameters:**
| Param | Type | Description |
|-------|------|-------------|
| page | int | Page number (default: 0) |
| size | int | Page size (default: 20) |
| category | string | Filter by category |
| appId | long | Filter by payment app |
| merchantId | long | Filter by merchant |
| startDate | string | Start date (ISO) |
| endDate | string | End date (ISO) |
| search | string | Search query |

### POST /transactions
Create a new transaction.

```json
{
  "merchantId": 1,
  "paymentAppId": 2,
  "amount": 250.00,
  "category": "Food",
  "upiId": "merchant@upi",
  "reason": "Lunch",
  "notes": "Office lunch",
  "tags": "food,office",
  "expectedCashback": 10.00
}
```

### PUT /transactions/{id}
Update transaction (e.g., add reason, actual cashback).

### GET /transactions/{id}
Get transaction details.

### DELETE /transactions/{id}
Delete a transaction.

### GET /transactions/pending-reasons
Get transactions without reasons.

### PATCH /transactions/{id}/reason
Quick-update reason only.

---

## Recommendation Endpoints

### POST /recommendations/calculate
Get ranked payment app recommendations.

**Request:**
```json
{
  "merchantName": "Swiggy",
  "merchantUpiId": "swiggy@upi",
  "amount": 450.00,
  "category": "Food"
}
```

**Response:**
```json
{
  "recommendations": [
    {
      "rank": 1,
      "appId": 1,
      "appName": "super.money",
      "score": 94,
      "expectedCashback": 25.00,
      "confidence": 91,
      "reasons": [
        "First Payment Bonus",
        "Merchant Cashback Active",
        "Best Historical Performance"
      ],
      "isRecommended": true
    },
    {
      "rank": 2,
      "appId": 3,
      "appName": "Google Pay",
      "score": 72,
      "expectedCashback": 10.00,
      "confidence": 85,
      "reasons": ["High Success Rate", "Category Match"]
    }
  ],
  "context": {
    "merchant": "Swiggy",
    "amount": 450.00,
    "rulesApplied": 4,
    "offersFound": 2
  }
}
```

---

## Payment Apps Endpoints

### GET /payment-apps
List all configured payment apps.

### POST /payment-apps
Add a new payment app.

### PUT /payment-apps/{id}
Update payment app details.

### PATCH /payment-apps/{id}/installed
Mark app as installed/uninstalled.

### GET /payment-apps/{id}/stats
Get app performance statistics.

---

## Offers Endpoints

### GET /offers
List all offers with filters.

### POST /offers
Create a new offer.

```json
{
  "name": "Swiggy 10% Cashback",
  "appId": 1,
  "merchantId": 5,
  "category": "Food",
  "minAmount": 200,
  "maxAmount": 1000,
  "cashbackAmount": 50,
  "cashbackPercentage": 10,
  "rewardType": "CASHBACK",
  "expiryDate": "2026-07-31T23:59:59",
  "conditions": "Min order ₹200",
  "priority": 5,
  "confidence": 80,
  "source": "App Notification"
}
```

### PUT /offers/{id}
Update offer.

### DELETE /offers/{id}
Delete offer.

### GET /offers/active
Get currently active offers.

### PATCH /offers/{id}/status
Update offer status.

---

## Merchants Endpoints

### GET /merchants
List merchants.

### GET /merchants/{id}
Get merchant details with intelligence.

### POST /merchants
Create merchant (auto-created on first scan).

### GET /merchants/{id}/transactions
Get merchant transaction history.

### GET /merchants/{id}/recommended-app
Get recommended app for merchant.

---

## Rules Endpoints

### GET /rules
List all rules.

### POST /rules
Create a new rule.

```json
{
  "name": "Small Payments Prefer Slice",
  "description": "For amounts less than ₹100, prefer Slice",
  "conditionType": "AMOUNT_LESS_THAN",
  "conditionJson": "{\"field\":\"amount\",\"operator\":\"LESS_THAN\",\"value\":100}",
  "actionType": "INCREASE_SCORE",
  "actionJson": "{\"targetApp\":\"Slice\",\"scoreBoost\":20,\"reason\":\"Best for small payments\"}",
  "priority": 10
}
```

### PUT /rules/{id}
Update rule.

### DELETE /rules/{id}
Delete rule.

### PATCH /rules/{id}/toggle
Toggle rule active/inactive.

---

## Analytics Endpoints

### GET /analytics/dashboard
Get dashboard summary.

**Response:**
```json
{
  "currentMonthSpending": 15420.00,
  "todaySpending": 850.00,
  "cashbackEarned": 612.00,
  "moneySaved": 1140.00,
  "pendingReasons": 6,
  "totalTransactions": 142,
  "topRecommendedApp": "super.money",
  "monthlyBudget": 30000.00,
  "budgetUtilization": 51.4
}
```

### GET /analytics/spending
Get spending analytics.

**Query Parameters:** period (daily|weekly|monthly|yearly)

### GET /analytics/cashback
Get cashback analytics per app.

### GET /analytics/categories
Get category distribution.

### GET /analytics/merchants
Get merchant analytics.

### GET /analytics/app-usage
Get payment app usage distribution.

---

## AI Advisor Endpoints

### GET /advisor/insights
Get AI-generated insights.

### GET /advisor/missed-cashback
Get missed cashback opportunities.

### GET /advisor/strategies
Get recommended payment strategies.

---

## Reports Endpoints

### GET /reports/generate
Generate report.

**Query Parameters:**
| Param | Type | Options |
|-------|------|---------|
| type | string | daily, weekly, monthly, yearly |
| format | string | json, csv, pdf |
| startDate | string | ISO date |
| endDate | string | ISO date |

---

## Payment Strategies Endpoints

### GET /strategies
List payment strategies.

### POST /strategies
Create payment strategy.

### PUT /strategies/{id}
Update strategy.

### GET /strategies/recommend
Get strategy recommendation for context.

---

## Search Endpoint

### GET /search
Universal search.

**Query Parameters:**
| Param | Type | Description |
|-------|------|-------------|
| q | string | Search query |
| type | string | merchant, app, transaction, category |

---

## Error Responses

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "details": [
    {
      "field": "amount",
      "message": "Amount must be greater than 0"
    }
  ],
  "timestamp": "2026-06-27T10:30:00Z"
}
```

## Rate Limiting

- 100 requests per minute per user
- 429 Too Many Requests when exceeded
