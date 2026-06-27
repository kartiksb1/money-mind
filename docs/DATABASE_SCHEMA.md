# MoneyMind - Database Schema

## Entity Relationship Diagram

```
┌──────────────┐     ┌──────────────────┐     ┌──────────────────┐
│    Users     │     │   Transactions   │     │    Merchants     │
├──────────────┤     ├──────────────────┤     ├──────────────────┤
│ id (PK)      │◄────│ user_id (FK)     │     │ id (PK)          │
│ email        │     │ id (PK)          │────►│ name             │
│ password     │     │ merchant_id (FK) │     │ upi_id           │
│ name         │     │ payment_app_id   │     │ address          │
│ created_at   │     │ amount           │     │ category         │
│ updated_at   │     │ status           │     │ total_visits     │
└──────────────┘     │ expected_cashback│     │ total_spend      │
                     │ actual_cashback  │     │ avg_spend        │
                     │ category         │     │ preferred_app_id │
                     │ reason           │     │ cashback_earned  │
                     │ notes            │     │ last_visit       │
                     │ tags             │     │ created_at       │
                     │ location         │     └──────────────────┘
                     │ screenshot_url   │
                     │ payment_ref      │            ┌──────────────────┐
                     │ created_at       │            │  Payment Apps    │
                     │ updated_at       │            ├──────────────────┤
                     └──────────────────┘            │ id (PK)          │
                                                     │ name             │
┌──────────────────┐     ┌──────────────────┐       │ package_name     │
│     Offers       │     │      Rules       │       │ icon_url         │
├──────────────────┤     ├──────────────────┤       │ is_active        │
│ id (PK)          │     │ id (PK)          │       │ total_cashback   │
│ name             │     │ name             │       │ avg_cashback     │
│ app_id (FK)      │     │ condition_json   │       │ success_rate     │
│ merchant_id (FK) │     │ action_json      │       │ total_txns       │
│ category         │     │ priority         │       │ created_at       │
│ min_amount       │     │ is_active        │       └──────────────────┘
│ max_amount       │     │ created_at       │
│ cashback_amount  │     │ updated_at       │       ┌──────────────────┐
│ reward_type      │     └──────────────────┘       │  Cashback Stats  │
│ expiry_date      │                                 ├──────────────────┤
│ conditions       │     ┌──────────────────┐       │ id (PK)          │
│ priority         │     │ Payment Strategy │       │ app_id (FK)      │
│ confidence       │     ├──────────────────┤       │ user_id (FK)     │
│ source           │     │ id (PK)          │       │ total_cashback   │
│ status           │     │ name             │       │ avg_cashback     │
│ created_at       │     │ category         │       │ highest_cashback │
└──────────────────┘     │ rules_json       │       │ lowest_cashback  │
                         │ app_rankings     │       │ success_rate     │
                         │ is_active        │       │ total_txns       │
                         │ created_at       │       │ monthly_cashback │
                         └──────────────────┘       │ yearly_cashback  │
                                                     │ best_merchant    │
                                                     │ worst_merchant   │
                                                     └──────────────────┘
```

## Tables

### users
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT |
| email | VARCHAR(255) | UNIQUE, NOT NULL |
| password_hash | VARCHAR(255) | NOT NULL |
| name | VARCHAR(100) | NOT NULL |
| monthly_budget | DECIMAL(12,2) | DEFAULT 0 |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

### payment_apps
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT |
| name | VARCHAR(100) | NOT NULL |
| package_name | VARCHAR(255) | UNIQUE, NOT NULL |
| icon_url | VARCHAR(500) | |
| deeplink_scheme | VARCHAR(100) | |
| is_installed | BOOLEAN | DEFAULT false |
| is_active | BOOLEAN | DEFAULT true |
| total_cashback | DECIMAL(12,2) | DEFAULT 0 |
| avg_cashback | DECIMAL(12,2) | DEFAULT 0 |
| highest_cashback | DECIMAL(12,2) | DEFAULT 0 |
| lowest_cashback | DECIMAL(12,2) | DEFAULT 0 |
| success_rate | DECIMAL(5,2) | DEFAULT 0 |
| total_transactions | INTEGER | DEFAULT 0 |
| best_merchant | VARCHAR(255) | |
| worst_merchant | VARCHAR(255) | |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

### merchants
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT |
| name | VARCHAR(255) | NOT NULL |
| upi_id | VARCHAR(255) | UNIQUE |
| address | TEXT | |
| category | VARCHAR(100) | |
| total_visits | INTEGER | DEFAULT 0 |
| total_spend | DECIMAL(12,2) | DEFAULT 0 |
| avg_spend | DECIMAL(12,2) | DEFAULT 0 |
| preferred_app_id | BIGINT | FK → payment_apps.id |
| recommended_app_id | BIGINT | FK → payment_apps.id |
| cashback_earned | DECIMAL(12,2) | DEFAULT 0 |
| last_visit | TIMESTAMP | |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

### transactions
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT |
| user_id | BIGINT | FK → users.id, NOT NULL |
| merchant_id | BIGINT | FK → merchants.id |
| payment_app_id | BIGINT | FK → payment_apps.id |
| amount | DECIMAL(12,2) | NOT NULL |
| status | VARCHAR(20) | NOT NULL |
| expected_cashback | DECIMAL(12,2) | DEFAULT 0 |
| actual_cashback | DECIMAL(12,2) | DEFAULT 0 |
| category | VARCHAR(100) | |
| reason | VARCHAR(500) | DEFAULT 'Pending' |
| notes | TEXT | |
| tags | VARCHAR(500) | |
| location | VARCHAR(255) | |
| screenshot_url | VARCHAR(500) | |
| payment_reference | VARCHAR(255) | |
| upi_id | VARCHAR(255) | |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

### offers
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT |
| name | VARCHAR(255) | NOT NULL |
| app_id | BIGINT | FK → payment_apps.id |
| merchant_id | BIGINT | FK → merchants.id |
| category | VARCHAR(100) | |
| min_amount | DECIMAL(12,2) | DEFAULT 0 |
| max_amount | DECIMAL(12,2) | DEFAULT 999999 |
| cashback_amount | DECIMAL(12,2) | DEFAULT 0 |
| cashback_percentage | DECIMAL(5,2) | DEFAULT 0 |
| reward_type | VARCHAR(50) | |
| expiry_date | TIMESTAMP | |
| conditions | TEXT | |
| priority | INTEGER | DEFAULT 0 |
| confidence | DECIMAL(5,2) | DEFAULT 50 |
| source | VARCHAR(100) | |
| status | VARCHAR(20) | DEFAULT 'ACTIVE' |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

### rules
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT |
| name | VARCHAR(255) | NOT NULL |
| description | TEXT | |
| condition_type | VARCHAR(50) | NOT NULL |
| condition_json | TEXT | NOT NULL |
| action_type | VARCHAR(50) | NOT NULL |
| action_json | TEXT | NOT NULL |
| priority | INTEGER | DEFAULT 0 |
| is_active | BOOLEAN | DEFAULT true |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

### cashback_stats
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT |
| user_id | BIGINT | FK → users.id |
| app_id | BIGINT | FK → payment_apps.id |
| month | INTEGER | |
| year | INTEGER | |
| total_cashback | DECIMAL(12,2) | DEFAULT 0 |
| total_transactions | INTEGER | DEFAULT 0 |
| avg_cashback | DECIMAL(12,2) | DEFAULT 0 |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

### payment_strategies
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT |
| name | VARCHAR(100) | NOT NULL |
| category | VARCHAR(100) | NOT NULL |
| description | TEXT | |
| rules_json | TEXT | |
| app_rankings_json | TEXT | |
| is_active | BOOLEAN | DEFAULT true |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

## Indexes

```sql
CREATE INDEX idx_transactions_user_id ON transactions(user_id);
CREATE INDEX idx_transactions_merchant_id ON transactions(merchant_id);
CREATE INDEX idx_transactions_created_at ON transactions(created_at);
CREATE INDEX idx_transactions_category ON transactions(category);
CREATE INDEX idx_offers_app_id ON offers(app_id);
CREATE INDEX idx_offers_status ON offers(status);
CREATE INDEX idx_offers_expiry ON offers(expiry_date);
CREATE INDEX idx_merchants_upi_id ON merchants(upi_id);
CREATE INDEX idx_merchants_category ON merchants(category);
CREATE INDEX idx_rules_is_active ON rules(is_active);
CREATE INDEX idx_cashback_stats_app_month ON cashback_stats(app_id, month, year);
```
