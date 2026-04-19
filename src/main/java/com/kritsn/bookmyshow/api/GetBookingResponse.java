package com.kritsn.bookmyshow.api;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record GetBookingResponse(
        String bookingRef,
        String userId,
        Long showId,
        String movieTitle,
        String theatreName,
        LocalDateTime showStartTime,
        List<String> seatNumbers,
        BigDecimal totalBeforeDiscount,
        BigDecimal totalDiscount,
        BigDecimal totalPayable,
        String status,
        LocalDateTime bookedAt
) {
}

