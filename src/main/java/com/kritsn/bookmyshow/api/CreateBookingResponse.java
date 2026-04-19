package com.kritsn.bookmyshow.api;

import java.math.BigDecimal;
import java.util.List;

public record CreateBookingResponse(
        String bookingRef,
        Long showId,
        List<String> seatNumbers,
        BigDecimal totalBeforeDiscount,
        BigDecimal totalDiscount,
        BigDecimal totalPayable
) {
}

