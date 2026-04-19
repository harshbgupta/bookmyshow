package com.kritsn.bookmyshow.api;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateShowResponse(
        Long showId,
        Long theatreId,
        Long movieId,
        LocalDateTime startTime,
        BigDecimal basePrice,
        int totalSeats,
        String status
) {
}

