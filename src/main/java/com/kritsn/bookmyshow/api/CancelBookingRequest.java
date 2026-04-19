package com.kritsn.bookmyshow.api;

import jakarta.validation.constraints.NotBlank;

public record CancelBookingRequest(
        @NotBlank String reason
) {
}

