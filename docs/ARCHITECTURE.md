# MoneyMind - Project Architecture

## System Architecture Overview

```
┌─────────────────────────────────────────────────────────────┐
│                    Flutter Mobile App                         │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐  │
│  │Dashboard │  │ Scan&Pay │  │Recommend │  │Analytics │  │
│  └────┬─────┘  └────┬─────┘  └────┬─────┘  └────┬─────┘  │
│       │              │              │              │         │
│  ┌────┴──────────────┴──────────────┴──────────────┴────┐  │
│  │              Riverpod State Management                 │  │
│  └────┬──────────────┬──────────────┬──────────────┬────┘  │
│       │              │              │              │         │
│  ┌────┴──────────────┴──────────────┴──────────────┴────┐  │
│  │              Repository Layer                          │  │
│  └────┬──────────────────────────────────────────┬──────┘  │
│       │                                          │         │
│  ┌────┴────┐                              ┌─────┴─────┐   │
│  │Local DB │                              │ REST API  │   │
│  │(SQLite) │                              │  Client   │   │
│  └─────────┘                              └─────┬─────┘   │
└──────────────────────────────────────────────────┼──────────┘
                                                   │
                                          HTTPS/JWT│
                                                   │
┌──────────────────────────────────────────────────┼──────────┐
│                  Spring Boot Backend             │          │
│  ┌───────────────────────────────────────────────┴──────┐  │
│  │                 REST Controllers                       │  │
│  └───────┬───────────────┬───────────────┬──────────────┘  │
│          │               │               │                  │
│  ┌───────┴───┐   ┌──────┴──────┐  ┌────┴─────┐           │
│  │  Service  │   │Recommendation│  │  Rule    │           │
│  │  Layer    │   │   Engine     │  │  Engine  │           │
│  └───────┬───┘   └──────┬──────┘  └────┬─────┘           │
│          │               │               │                  │
│  ┌───────┴───────────────┴───────────────┴──────────────┐  │
│  │              Repository Layer (JPA)                    │  │
│  └───────────────────────┬──────────────────────────────┘  │
│                          │                                  │
│  ┌───────────────────────┴──────────────────────────────┐  │
│  │                  PostgreSQL Database                   │  │
│  └───────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
```

## Clean Architecture Layers

### Presentation Layer (Flutter)
- Widgets and Pages
- State Management (Riverpod)
- Navigation
- UI Components

### Domain Layer
- Entities (Business Objects)
- Use Cases
- Repository Interfaces
- Value Objects

### Data Layer
- Repository Implementations
- Data Sources (Local + Remote)
- Models (DTOs)
- Mappers

## Design Patterns

| Pattern | Usage |
|---------|-------|
| Clean Architecture | Overall app structure |
| MVVM | Presentation layer |
| Repository | Data access abstraction |
| Strategy | Recommendation scoring |
| Chain of Responsibility | Rule evaluation |
| Observer | State management |
| Factory | Entity creation |
| Singleton | Service instances |
| Builder | Complex object creation |
| Adapter | External API integration |

## Module Dependency Graph

```
presentation → domain ← data
     │            │         │
     └────────────┼─────────┘
                  │
              core/shared
```

## Data Flow

### Payment Flow
```
QR Scan → Decode → Amount Entry → Recommendation Engine
    → Rule Evaluation → Score Calculation → Ranking
    → User Selection → App Launch → Return
    → Transaction Record → Analytics Update → Learning
```

### Recommendation Flow
```
Input: (merchant, amount, category, time, history)
    → Fetch active offers
    → Evaluate all rules
    → Calculate per-app scores
    → Apply user preferences
    → Apply historical performance
    → Rank applications
    → Output: Ranked list with scores and reasons
```

## Security Architecture

- JWT-based authentication
- Token refresh mechanism
- Encrypted local storage
- Certificate pinning for API calls
- Biometric authentication option

## Scalability Considerations

- Feature-first modular structure
- Plugin architecture for payment apps
- Extensible rule engine (no recompilation)
- Configurable scoring weights
- Database migration support
- API versioning
