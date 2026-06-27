# MoneyMind - Complete Folder Structure

```
MoneyMind/
│
├── README.md                              # Project overview & quick start
├── .gitignore                             # Git ignore rules
├── docker-compose.yml                     # Docker setup (PostgreSQL + Backend)
│
├── docs/                                  # All documentation
│   ├── ARCHITECTURE.md                    # System architecture & diagrams
│   ├── DATABASE_SCHEMA.md                 # ER diagram & table definitions
│   ├── API_DOCUMENTATION.md              # REST API reference
│   ├── RECOMMENDATION_ENGINE.md          # Scoring algorithm docs
│   ├── RULE_ENGINE.md                     # Rule system documentation
│   ├── SETUP_GUIDE.md                     # Installation & setup
│   ├── DEVELOPER_GUIDE.md                # Developer workflow & conventions
│   ├── USER_MANUAL.md                     # End-user guide
│   ├── ROADMAP.md                         # Future enhancements
│   └── FOLDER_STRUCTURE.md               # This file
│
├── backend/                               # Spring Boot Backend
│   ├── build.gradle                       # Gradle build config
│   ├── settings.gradle                    # Gradle settings
│   ├── gradlew.bat                        # Gradle wrapper (Windows)
│   ├── Dockerfile                         # Docker build file
│   │
│   ├── gradle/wrapper/
│   │   └── gradle-wrapper.properties      # Gradle version config
│   │
│   └── src/main/
│       ├── java/com/moneymind/
│       │   ├── MoneyMindApplication.java  # Spring Boot entry point
│       │   │
│       │   ├── config/                    # Configuration
│       │   │   ├── SecurityConfig.java    # JWT security setup
│       │   │   └── DataSeeder.java        # Initial data seeding
│       │   │
│       │   ├── controller/                # REST API Controllers
│       │   │   ├── AuthController.java    # Authentication endpoints
│       │   │   ├── TransactionController.java
│       │   │   ├── RecommendationController.java
│       │   │   ├── AnalyticsController.java
│       │   │   ├── PaymentAppController.java
│       │   │   ├── OfferController.java
│       │   │   └── RuleController.java
│       │   │
│       │   ├── dto/                       # Data Transfer Objects
│       │   │   ├── AuthRequest.java
│       │   │   ├── AuthResponse.java
│       │   │   ├── TransactionDto.java
│       │   │   ├── RecommendationRequest.java
│       │   │   ├── RecommendationResponse.java
│       │   │   └── DashboardDto.java
│       │   │
│       │   ├── entity/                    # JPA Entities
│       │   │   ├── User.java
│       │   │   ├── PaymentApp.java
│       │   │   ├── Merchant.java
│       │   │   ├── Transaction.java
│       │   │   ├── Offer.java
│       │   │   ├── Rule.java
│       │   │   ├── CashbackStat.java
│       │   │   └── PaymentStrategy.java
│       │   │
│       │   ├── repository/                # Data Repositories (JPA)
│       │   │   ├── UserRepository.java
│       │   │   ├── PaymentAppRepository.java
│       │   │   ├── MerchantRepository.java
│       │   │   ├── TransactionRepository.java
│       │   │   ├── OfferRepository.java
│       │   │   ├── RuleRepository.java
│       │   │   └── CashbackStatRepository.java
│       │   │
│       │   ├── service/                   # Business Logic
│       │   │   ├── AuthService.java
│       │   │   ├── TransactionService.java
│       │   │   └── AnalyticsService.java
│       │   │
│       │   ├── engine/                    # Recommendation Engine
│       │   │   ├── RecommendationEngine.java    # Main engine
│       │   │   ├── PaymentContext.java          # Context model
│       │   │   ├── ScoreCalculator.java         # Strategy interface
│       │   │   └── calculators/                 # Score implementations
│       │   │       ├── OfferScoreCalculator.java
│       │   │       ├── CashbackHistoryCalculator.java
│       │   │       ├── FirstPaymentBonusCalculator.java
│       │   │       └── SuccessRateCalculator.java
│       │   │
│       │   └── security/                  # Security Layer
│       │       ├── JwtTokenProvider.java
│       │       └── JwtAuthenticationFilter.java
│       │
│       └── resources/
│           └── application.yml            # Application configuration
│
└── frontend/                              # Flutter Mobile App
    ├── pubspec.yaml                       # Flutter dependencies
    │
    ├── android/app/src/main/
    │   └── AndroidManifest.xml            # Android permissions & config
    │
    └── lib/
        ├── main.dart                      # App entry point
        │
        ├── core/                          # Core utilities & config
        │   ├── constants/
        │   │   ├── api_constants.dart     # API endpoint URLs
        │   │   └── app_constants.dart     # App-wide constants
        │   ├── network/
        │   │   └── api_client.dart        # Dio HTTP client with JWT
        │   ├── router/
        │   │   └── app_router.dart        # GoRouter navigation
        │   ├── theme/
        │   │   └── app_theme.dart         # Material 3 theme
        │   └── services/
        │       └── payment_launcher.dart  # UPI app launcher
        │
        ├── domain/                        # Domain layer (models)
        │   └── models/
        │       ├── transaction.dart
        │       ├── recommendation.dart
        │       └── dashboard.dart
        │
        ├── data/                          # Data layer (repositories)
        │   └── repositories/
        │       ├── transaction_repository.dart
        │       ├── recommendation_repository.dart
        │       └── dashboard_repository.dart
        │
        ├── di/                            # Dependency Injection
        │   └── providers.dart             # Riverpod providers
        │
        └── presentation/                  # UI layer
            ├── pages/
            │   ├── home/
            │   │   └── home_page.dart     # Dashboard home screen
            │   ├── scan/
            │   │   └── scan_page.dart     # QR scan & amount entry
            │   ├── recommendation/
            │   │   └── recommendation_page.dart  # Ranked app cards
            │   ├── history/
            │   │   └── history_page.dart  # Transaction history
            │   ├── analytics/
            │   │   └── analytics_page.dart # Charts & analytics
            │   ├── offers/
            │   │   └── offers_page.dart   # Offer management
            │   ├── rules/
            │   │   └── rules_page.dart    # Rule engine UI
            │   └── settings/
            │       └── settings_page.dart # App settings
            │
            └── widgets/
                ├── shell/
                │   └── app_shell.dart     # Bottom nav + FAB
                └── cards/
                    ├── stat_card.dart      # Statistics card
                    ├── insight_card.dart   # AI insight card
                    └── quick_action_card.dart  # Quick action button
```

## Module Responsibilities

| Module | Responsibility |
|--------|---------------|
| `core/` | Framework utilities, networking, routing, theme |
| `domain/` | Business entities, value objects |
| `data/` | API calls, local DB, repository implementations |
| `di/` | Dependency injection setup (Riverpod) |
| `presentation/` | UI widgets, pages, state |

## Backend Module Responsibilities

| Package | Responsibility |
|---------|---------------|
| `config/` | Spring configuration, security, data seeding |
| `controller/` | REST API endpoints |
| `dto/` | Request/response data objects |
| `entity/` | JPA database entities |
| `repository/` | Database queries |
| `service/` | Business logic |
| `engine/` | Recommendation & rule engine |
| `security/` | JWT authentication |
