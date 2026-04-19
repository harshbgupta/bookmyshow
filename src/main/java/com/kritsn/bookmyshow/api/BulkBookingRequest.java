package com.kritsn.bookmyshow.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record BulkBookingRequest(
        @NotEmpty List<@Valid CreateBookingRequest> bookings
) {
}

