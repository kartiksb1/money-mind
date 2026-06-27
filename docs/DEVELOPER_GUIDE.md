# MoneyMind - Developer Guide

## Architecture Overview

MoneyMind follows **Clean Architecture** principles with a clear separation between:
- **Presentation Layer** - UI components and state management
- **Domain Layer** - Business logic, entities, and use cases
- **Data Layer** - Repository implementations, API clients, and local storage

## Backend Development

### Adding a New API Endpoint

1. Create/update the Entity in `entity/`
2. Create a Repository interface in `repository/`
3. Create a Service class in `service/`
4. Create a Controller in `controller/`
5. Create DTOs in `dto/`

### Adding a New Score Calculator

```java
@Component
public class MyNewCalculator implements ScoreCalculator {
    
    @Override
    public BigDecimal calculate(PaymentApp app, PaymentContext context) {
        // Your scoring logic
        return BigDecimal.ZERO;
    }

    @Override
    public double getWeight() {
        return 0.05; // Adjust total weights to sum to 1.0
    }

    @Override
    public String getName() {
        return "My New Score";
    }

    @Override
    public List<String> getReasons() {
        return List.of("My reason");
    }
}
```

The calculator is automatically picked up via Spring's component scanning.

### Adding a New Rule Condition Type

1. Add the type to the `conditionType` field in the Rule entity
2. Update `RecommendationEngine.evaluateCondition()` switch statement
3. Document the new type in the Rule Engine docs

### Database Migrations

Currently using Hibernate `ddl-auto: update`. For production, switch to Flyway:

```yaml
spring:
  flyway:
    enabled: true
    locations: classpath:db/migration
```

## Frontend Development

### Adding a New Page

1. Create the page in `lib/presentation/pages/<feature>/`
2. Register the route in `lib/core/router/app_router.dart`
3. Add navigation from relevant pages

### Adding a New Provider

```dart
final myFeatureProvider = StateNotifierProvider<MyNotifier, MyState>((ref) {
  return MyNotifier(ref.read(apiClientProvider));
});
```

### Adding a New Payment App

1. Add package name to `AppConstants.paymentApps` in `app_constants.dart`
2. Add to backend's `DataSeeder.java`
3. Update `AndroidManifest.xml` queries section

### Launching Payment Apps

```dart
import 'package:url_launcher/url_launcher.dart';

Future<void> launchPaymentApp(String packageName, String upiId, double amount) async {
  final upiUrl = 'upi://pay?pa=$upiId&am=$amount&cu=INR';
  
  // Try to launch specific app
  final intent = AndroidIntent(
    action: 'android.intent.action.VIEW',
    data: upiUrl,
    package: packageName,
  );
  await intent.launch();
}
```

## Project Conventions

### Code Style
- **Java:** Follow Google Java Style Guide
- **Dart:** Follow Effective Dart conventions
- **Naming:** camelCase for variables/methods, PascalCase for classes
- **Files:** snake_case for Dart files, PascalCase for Java files

### Git Workflow
- `main` - stable release
- `develop` - integration branch
- `feature/*` - feature branches
- `fix/*` - bug fix branches

### Commit Messages
```
type(scope): description

feat(recommendation): add festival offer scoring
fix(transactions): correct cashback calculation
docs(api): update endpoint documentation
```

## Testing

### Backend Tests
```bash
cd backend
./gradlew test
```

### Frontend Tests
```bash
cd frontend
flutter test
```

## Common Tasks

### Reset Database
```sql
DROP DATABASE moneymind;
CREATE DATABASE moneymind;
```
Then restart the backend (data seeder will re-populate defaults).

### Update Payment App Stats
Stats are automatically updated on each transaction. To manually recalculate:
```sql
UPDATE payment_apps SET 
  total_cashback = (SELECT COALESCE(SUM(actual_cashback), 0) FROM transactions WHERE payment_app_id = payment_apps.id),
  total_transactions = (SELECT COUNT(*) FROM transactions WHERE payment_app_id = payment_apps.id);
```

### Export Data
Use the `/api/v1/reports/generate` endpoint with format parameter (json, csv, pdf).
