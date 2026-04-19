package com.kritsn.bookmyshow.api;

import java.math.BigDecimal;

public record CancelBookingResponse(
        String bookingRef,
        String status,
        BigDecimal refundAmount,
        String message
) {
}

