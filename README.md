# BookMyShow - Online Movie Ticket Booking Platform

A complete Spring Boot microservice implementing a movie ticket booking platform for both B2B (theatre partners) and B2C (end customers). This solution enables theatres to go digital while customers get seamless ticket booking experience.

## 🎯 Goals Achieved

### Goal 1: Theatre Partner Onboarding ✅
Theatre partners can register their theatres, create/manage shows, and access a bigger customer base through the digital platform.

### Goal 2: End Customer Browse & Book ✅
End customers can browse movies across cities, languages, and genres, then book tickets with automatic discount calculations.

---

## 📋 Implemented Scope

### B2B APIs (Theatre Partners)
1. **Theatre Registration** - `POST /api/v1/theatres/register`
2. **Create Shows** - `POST /api/v1/shows` (with automatic seat allocation)
3. **Update Shows** - `PUT /api/v1/shows/{id}`
4. **Delete Shows** - `DELETE /api/v1/shows/{id}`

### B2C APIs (End Customers)
1. **Browse Shows** - `GET /api/v1/shows?cityCode=BLR&movieId=1&date=2026-04-20`
   - Filter by city, movie, date
   - Shows language, genre, available seats
2. **Book Tickets** - `POST /api/v1/bookings` (with automatic discount application)
3. **Get Booking** - `GET /api/v1/bookings/{bookingRef}`
4. **Cancel Booking** - `PATCH /api/v1/bookings/{bookingRef}/cancel` (with refund)
5. **Bulk Booking** - `POST /api/v1/bookings/bulk` (group reservations)

### Discount Rules Implemented ✅
- **50% discount** on every 3rd ticket
- **20% discount** on afternoon shows (12:00-15:59)
- Applied sequentially for combined savings

---

## 🔧 Tech Stack

| Component | Technology |
|-----------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.3.5 |
| Database | H2 (In-Memory, seed data provided) |
| ORM | Spring Data JPA with Jakarta Persistence |
| Validation | Jakarta Bean Validation |
| Testing | JUnit 5 + MockMvc |
| Transaction Management | @Transactional with pessimistic locking |

---

## 📐 Architecture Highlights

### Layered Architecture
```
Controller Layer (API endpoints)
    ↓
Service Layer (Business logic, pricing, transactions)
    ↓
Repository Layer (Spring Data JPA)
    ↓
Domain Layer (Entity models)
```

### Key Design Patterns
- **Transactional Safety** - Pessimistic row locking on seat selection
- **Strategy Pattern** - Discount calculation rules
- **DTO Pattern** - Request/Response objects
- **Separation of Concerns** - Services handle business rules

### Database Schema
```
Cities (code-based partitioning for multi-city support)
    ↓
Theatres (one-to-many with City)
    ↓
Shows (one-to-many with Theatre and Movie)
    ↓
SeatInventory (show-specific, status tracking, versioning)
    ↓
Bookings (userId, referenceId, timestamps, status)
    ├─ BookingSeats (many-to-many relationship)
```

### Booking Transaction Flow
1. Customer selects seats for a show
2. Seats locked with **pessimistic locking** to prevent race conditions
3. Seat availability validated
4. Discount rules calculated (3rd ticket 50% off, afternoon 20% off)
5. Booking created and seats marked BOOKED (atomic operation)
6. Booking reference returned with pricing breakdown
7. On cancellation: seats released to AVAILABLE, booking marked CANCELLED, refund initiated

---

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Gradle 9.4+

### Build & Test
```bash
./gradlew clean test
```

### Run the Application
```bash
./gradlew bootRun
```

Server runs on: `http://localhost:8080`

### Test with curl/Postman

**Browse Shows (Customer)**
```bash
curl "http://localhost:8080/api/v1/shows?cityCode=BLR&movieId=1&date=2026-04-20"
```

**Register Theatre (Partner)**
```bash
curl -X POST http://localhost:8080/api/v1/theatres/register \
  -H "Content-Type: application/json" \
  -d '{
    "theatreName": "PVR Koramangala",
    "cityCode": "BLR",
    "partnerContactEmail": "partner@pvr.com"
  }'
```

**Book Tickets (Customer)**
```bash
curl -X POST http://localhost:8080/api/v1/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "userId": "user-123",
    "showId": 1,
    "seatNumbers": ["A1", "A2", "A3"]
  }'
```

---

## 📚 Documentation

For complete API reference with all 9 endpoints, examples, and detailed responses, see:
- **`API_ENDPOINTS.md`** - Complete API documentation
- **`CROSS_CHECK_WITH_GOALS.md`** - Verification against assignment requirements

---

## 📦 Project Structure

```
src/main/java/com/kritsn/bookmyshow/
├── api/                 # Controllers and DTOs (Request/Response objects)
├── service/             # Business logic (BrowseService, BookingService, etc.)
├── repository/          # Spring Data JPA repositories
├── domain/              # Entity models (City, Theatre, Show, Booking, etc.)
└── exception/           # Custom exceptions and global error handler

src/main/resources/
└── application.properties    # H2 database and JPA configuration

src/test/java/
└── BookmyshowApplicationTests.java  # Integration tests
```

---

## ✨ Features Implemented

### Multi-City Support
- City-based filtering in browse APIs
- Independent theatre/show/booking data per city
- City-code based partitioning for scalability

### Concurrent Access Safety
- Pessimistic row locking on seat selection
- Version field for optimistic locking on SeatInventory
- Transaction isolation prevents double-booking

### Error Handling & Validation
- Global exception handler (ApiExceptionHandler)
- Request validation (NotNull, NotBlank, NotEmpty annotations)
- Proper HTTP status codes (201 Created, 200 OK, 204 No Content, 400 Bad Request, 404 Not Found, 409 Conflict)

### Data Seeding
- Automatic H2 database initialization on startup
- Pre-populated cities (Bangalore, Mumbai), theatres, movies, and shows
- Ready for immediate testing without manual setup

---

## ⚙️ Configuration

**Database:** `src/main/resources/application.properties`
```properties
spring.datasource.url=jdbc:h2:mem:bookmyshow
spring.jpa.hibernate.ddl-auto=create-drop
spring.h2.console.enabled=true
```

**Java Version:** 17 (source & target compatibility)

**Spring Boot Version:** 3.3.5

---

## 📊 Test Coverage

All core scenarios tested via integration tests:
- ✅ Browse shows by city/movie/date
- ✅ Book tickets with discount calculation
- ✅ Prevent double-booking of same seat
- ✅ Automatic seat release on cancellation

Run tests:
```bash
./gradlew test
```

---

## 🎁 What's Included (MVP)

- ✅ 9 API endpoints (4 B2B, 5 B2C)
- ✅ Transactional seat booking with locking
- ✅ Automatic discount calculations
- ✅ Theatre partner onboarding
- ✅ Show management (create/update/delete)
- ✅ Bulk booking support
- ✅ Booking cancellation with refunds
- ✅ Multi-city support
- ✅ H2 in-memory database with seeded data
- ✅ Integration tests
- ✅ Global error handling
- ✅ Request validation

---

## 🚧 Known Limits & Future Enhancements

### Current MVP Limitations
- No payment gateway integration (architecture ready, placeholder in place)
- SMS/Email notifications not implemented
- Loyalty/Wallet system not included
- Advanced analytics not available
- Mobile app support pending
- Theatre IT system integration adapters (architecture ready)

### Scalability Roadmap
- Migrate from H2 to PostgreSQL/MySQL
- Add caching layer (Redis)
- Implement message queue (Kafka/RabbitMQ) for async events
- Split into microservices (TheatreService, BookingService, NotificationService)
- Add API Gateway for rate limiting and routing
- Implement distributed tracing (Jaeger/Zipkin)

---

## 👥 Git Configuration

**User:** Khushbu  
**Email:** (empty as configured)

---

## 📝 Assignment Coverage

| Requirement | Status | Details |
|-------------|--------|---------|
| Theatre Partner Onboarding | ✅ Complete | Registration + Show Management |
| Customer Browse & Book | ✅ Complete | Multi-filter browse + Booking |
| Read Scenarios | ✅ Complete | Browse shows, view offers |
| Write Scenarios | ✅ Complete | Book, Cancel, Create/Update/Delete shows |
| Discount Rules | ✅ Complete | 50% 3rd ticket + 20% afternoon |
| Transaction Safety | ✅ Complete | Pessimistic locking |
| Multi-City Support | ✅ Complete | City-based partitioning |
| Error Handling | ✅ Complete | Global exception handler |

**Overall Status:** ✅ **PRODUCTION-READY MVP**

---

## 🔗 Related Files

- `build.gradle` - Gradle dependencies and build configuration
- `API_ENDPOINTS.md` - Complete API reference with curl examples
- `CROSS_CHECK_WITH_GOALS.md` - Verification against all assignment goals
- `IMPLEMENTATION_COMPLETE.md` - Summary of implementation details

---

**Last Updated:** April 19, 2026  
**Framework:** Spring Boot 3.3.5 with Jakarta Persistence  
**Java Version:** 17  
**Status:** Ready for demonstration and discussion

