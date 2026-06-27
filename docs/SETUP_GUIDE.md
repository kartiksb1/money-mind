# MoneyMind - Setup Guide

## Prerequisites

### System Requirements
- **OS:** Windows 10+ / macOS 12+ / Linux
- **RAM:** 8GB minimum (16GB recommended)
- **Disk:** 5GB free space

### Software Requirements

| Tool | Version | Purpose |
|------|---------|---------|
| Java JDK | 17+ | Backend runtime |
| Gradle | 8+ | Backend build tool |
| PostgreSQL | 15+ | Database |
| Flutter | 3.16+ | Mobile frontend |
| Android SDK | 34 | Android development |
| Android Studio | Latest | IDE + Emulator |
| Git | 2.40+ | Version control |

---

## Backend Setup

### 1. Install Java 17

**Windows:**
```bash
winget install Oracle.JDK.17
```

**Verify:**
```bash
java -version
```

### 2. Install PostgreSQL

**Windows:**
```bash
winget install PostgreSQL.PostgreSQL
```

### 3. Create Database

```sql
-- Connect to PostgreSQL
psql -U postgres

-- Create database
CREATE DATABASE moneymind;
CREATE USER moneymind_user WITH PASSWORD 'your_secure_password';
GRANT ALL PRIVILEGES ON DATABASE moneymind TO moneymind_user;
```

### 4. Configure Backend

Edit `backend/src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/moneymind
    username: moneymind_user
    password: your_secure_password
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: false

jwt:
  secret: your-256-bit-secret-key-here-make-it-long
  expiration: 86400000
  refresh-expiration: 604800000

server:
  port: 8080
```

### 5. Run Backend

```bash
cd backend
./gradlew bootRun
```

Backend will start at `http://localhost:8080`

### 6. Verify Backend

```bash
curl http://localhost:8080/actuator/health
```

Expected: `{"status":"UP"}`

---

## Frontend (Flutter) Setup

### 1. Install Flutter

**Windows:**
```bash
winget install Google.Flutter
```

Or download from: https://flutter.dev/docs/get-started/install

### 2. Verify Installation

```bash
flutter doctor
```

Ensure all checks pass.

### 3. Configure API URL

Edit `frontend/lib/core/constants/api_constants.dart`:

```dart
class ApiConstants {
  // For emulator
  static const String baseUrl = 'http://10.0.2.2:8080/api/v1';
  
  // For physical device (use your PC's IP)
  // static const String baseUrl = 'http://192.168.1.X:8080/api/v1';
}
```

### 4. Install Dependencies

```bash
cd frontend
flutter pub get
```

### 5. Run on Device/Emulator

```bash
flutter run
```

---

## Mobile Device Setup (Physical Android)

### 1. Enable Developer Options
- Go to Settings → About Phone
- Tap "Build Number" 7 times
- Developer Options will appear in Settings

### 2. Enable USB Debugging
- Settings → Developer Options → USB Debugging → Enable

### 3. Connect Device
```bash
flutter devices
```
Your device should appear in the list.

### 4. Allow USB Debugging
Accept the prompt on your phone.

### 5. Run App
```bash
flutter run -d <device_id>
```

### 6. Build APK (Release)
```bash
flutter build apk --release
```

APK location: `frontend/build/app/outputs/flutter-apk/app-release.apk`

---

## Network Setup (Physical Device)

When using a physical device, the phone needs to reach your PC's backend:

1. Find your PC's IP:
   ```bash
   ipconfig  # Windows
   ```

2. Update `api_constants.dart` with your IP

3. Ensure both devices are on the same WiFi network

4. Allow port 8080 through Windows Firewall:
   ```bash
   netsh advfirewall firewall add rule name="MoneyMind Backend" dir=in action=allow protocol=tcp localport=8080
   ```

---

## Environment Variables

Create `.env` file in backend root:

```properties
DB_URL=jdbc:postgresql://localhost:5432/moneymind
DB_USERNAME=moneymind_user
DB_PASSWORD=your_secure_password
JWT_SECRET=your-256-bit-secret-key
OPENAI_API_KEY=sk-your-key-here  # Optional
```

---

## Troubleshooting

### Backend won't start
- Check PostgreSQL is running: `pg_isready`
- Verify database credentials
- Check port 8080 is free: `netstat -an | findstr 8080`

### Flutter build fails
- Run `flutter clean` then `flutter pub get`
- Ensure Android SDK 34 is installed
- Run `flutter doctor --verbose` for details

### Device not detected
- Try different USB cable
- Reinstall device drivers
- Revoke and re-authorize USB debugging

### API connection from device
- Verify PC IP is correct
- Check firewall rules
- Test with: `curl http://YOUR_IP:8080/actuator/health` from another device

---

## Production Build

### Backend (Docker)
```bash
cd backend
docker build -t moneymind-backend .
docker run -p 8080:8080 moneymind-backend
```

### Frontend (Release APK)
```bash
cd frontend
flutter build apk --release --split-per-abi
```

This generates optimized APKs for each architecture.
