# BookMyShow Assignment MVP (Service Only)

This implementation covers two assignment scenarios with an industry-style backend approach.

## Implemented scope

1. **Read scenario**: Browse theatres and show timings for a selected movie, city, and date.
2. **Write scenario**: Book movie tickets by selecting show + seats.
3. **Offer rules**:
   - 50% discount on every third ticket.
   - 20% discount on afternoon shows (12:00-15:59).

## Tech choices

- Java 17
- Spring Boot (Web, Validation, Data JPA)
- H2 in-memory DB
- JUnit + MockMvc integration tests

## API contracts

### Browse shows

`GET /api/v1/shows?cityCode=BLR&movieId=1&date=2026-04-20`

### Book tickets

`POST /api/v1/bookings`

```json
{
  "userId": "user-1",
  "showId": 1,
  "seatNumbers": ["A1", "A2", "A3"]
}
```

## Design notes

- Booking is transactional and uses pessimistic row locking on selected seats to prevent concurrent double booking.
- Seat inventory is show-specific (`seat_inventory` table).
- Data is seeded on startup for quick testing.
- Discount policy is sequential:
  1. Apply third-ticket discount.
  2. Apply afternoon discount on the remaining amount.

## Quick try

```bash
./gradlew test
./gradlew bootRun
```

Once running, hit APIs with curl/Postman.

## Known limits (MVP)

- No payment gateway integration yet (placeholder for next step).
- No cancellation/refund flow yet.
- No hold-expiry workflow; seats are directly confirmed as booked within transaction.

