package com.kritsn.bookmyshow.api;

import java.util.List;

public record BulkBookingResponse(
        int totalRequested,
        int successCount,
        int failureCount,
        List<BookingResult> results
) {
    public record BookingResult(
            String bookingRef,
            String status,
            String message
    ) {
    }
}

