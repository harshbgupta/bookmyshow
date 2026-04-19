package com.kritsn.bookmyshow.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CreateBookingRequest(
        @NotBlank String userId,
        @NotNull Long showId,
        @NotEmpty List<@NotBlank String> seatNumbers
) {
}

