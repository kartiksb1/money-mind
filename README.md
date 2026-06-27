# MoneyMind - AI Personal Payment Intelligence Platform

## Overview

MoneyMind is a premium, production-quality Android application that acts as your **Personal Payment Hub and Payment Intelligence Platform**. It is the single app you open before making any UPI payment, intelligently recommending the best payment app to maximize cashback and savings.

## Core Philosophy

> Before every payment: "Which payment app should I use right now to maximize my profit?"
> After every payment: "How did this payment affect my spending, cashback, and future recommendations?"

## Key Features

- **QR Code Scanning** - Scan any UPI QR code and decode merchant details
- **Intelligent Recommendations** - AI-powered payment app recommendation engine
- **Payment Launcher** - One-tap launch to any payment app with prefilled details
- **Complete Payment History** - Auto-maintained transaction records
- **Adaptive Learning** - Gets smarter after every payment
- **Cashback Analytics** - Track and optimize cashback earnings
- **Merchant Intelligence** - Per-merchant payment insights
- **AI Advisor** - Proactive financial insights and suggestions
- **Offer Knowledge Base** - Centralized offer management
- **Custom Rule Engine** - Configurable, no-code recommendation rules

## Tech Stack

### Frontend (Mobile)
- **Framework:** Flutter
- **Design:** Material Design 3
- **State Management:** Riverpod
- **Architecture:** Clean Architecture + MVVM
- **Local DB:** SQLite / Drift

### Backend
- **Framework:** Java Spring Boot 3
- **Database:** PostgreSQL
- **Authentication:** JWT
- **API:** RESTful APIs
- **Documentation:** OpenAPI / Swagger

### Optional Integrations
- Firebase (Push Notifications, Analytics)
- OpenAI API (AI Reasoning)
- ML Recommendation Engine
- OCR Scanner

## Supported Payment Apps

| App | Package Name |
|-----|-------------|
| super.money | com.super.money |
| Slice | com.slice |
| Google Pay | com.google.android.apps.nbu.paisa.user |
| Paytm | net.one97.paytm |
| BHIM | in.org.npci.upiapp |

Architecture supports adding new apps without changing core logic.

## Project Structure

```
MoneyMind/
├── backend/                    # Spring Boot Backend
│   ├── src/main/java/
│   │   └── com/moneymind/
│   │       ├── config/         # Configuration
│   │       ├── controller/     # REST Controllers
│   │       ├── dto/            # Data Transfer Objects
│   │       ├── entity/         # JPA Entities
│   │       ├── repository/     # Data Repositories
│   │       ├── service/        # Business Logic
│   │       ├── engine/         # Recommendation & Rule Engine
│   │       └── security/       # JWT & Auth
│   └── src/main/resources/
├── frontend/                   # Flutter Mobile App
│   └── lib/
│       ├── core/               # Core utilities
│       ├── data/               # Data layer
│       ├── domain/             # Domain layer
│       ├── presentation/       # UI layer
│       └── di/                 # Dependency Injection
├── docs/                       # Documentation
└── scripts/                    # Setup & utility scripts
```

## Quick Start

### Prerequisites
- Java 17+
- PostgreSQL 15+
- Flutter 3.16+
- Android SDK 34
- Gradle 8+

### Backend Setup
```bash
cd backend
./gradlew bootRun
```

### Frontend Setup
```bash
cd frontend
flutter pub get
flutter run
```

### Mobile Setup (Android)
1. Enable USB debugging on your Android device
2. Connect device via USB
3. Run `flutter devices` to verify connection
4. Run `flutter run` to install on device

See [docs/SETUP_GUIDE.md](docs/SETUP_GUIDE.md) for detailed setup instructions.

## Documentation

- [Project Architecture](docs/ARCHITECTURE.md)
- [Database Schema](docs/DATABASE_SCHEMA.md)
- [API Documentation](docs/API_DOCUMENTATION.md)
- [Recommendation Engine](docs/RECOMMENDATION_ENGINE.md)
- [Rule Engine](docs/RULE_ENGINE.md)
- [Setup Guide](docs/SETUP_GUIDE.md)
- [Developer Guide](docs/DEVELOPER_GUIDE.md)
- [User Manual](docs/USER_MANUAL.md)
- [Future Roadmap](docs/ROADMAP.md)

## License

Private - Personal Use Only
