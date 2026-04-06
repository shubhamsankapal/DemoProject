# Home Service SaaS (Android + Spring Boot)

हा project आता backend सोबत **proper Android frontend implementation** मध्ये upgrade केलेला आहे.

## Frontend (Android) - What is now proper

- Role-based auth flow (Customer / Provider / Admin)
- Validation + loading + error state handling (`UiState`)
- Reusable UI components (`AppSection`, `PrimaryLoading`)
- Customer app flow:
  - service selection
  - issue description
  - booking with Online/COD
  - booking history
  - rating/review action
- Provider app flow:
  - daily stats
  - nearby requests
  - accept + complete actions
- Admin app flow:
  - platform metrics
  - managed services list
- Repository layer with API contracts + mock mode for quick testing

## Backend (Spring Boot)

- Auth, Customer, Provider, Admin, Payment, Review controllers
- Matching logic via geo distance service
- JPA entities/repositories/services for core modules
- Global exception handling
- MySQL schema (`db_schema.sql`)

## Run

### Backend
```bash
cd backend
mvn spring-boot:run
```

### Android
1. Open `android-app` in Android Studio.
2. Sync Gradle.
3. Run on emulator/device.

## Local Demo

- Backend demo OTP: `123456`
- Android mock roles:
  - phone ending `11` -> Provider
  - phone ending `00` -> Admin
  - otherwise -> Customer

## Production Next

- Firebase OTP + JWT filter validation
- Real file upload + push notifications + maps live tracking
- Automated tests (unit + integration + UI tests)
