package com.kritsn.bookmyshow.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateShowRequest(
        @NotNull Long theatreId,
        @NotNull Long movieId,
        @NotNull LocalDateTime startTime,
        @NotNull @Positive BigDecimal basePrice,
        @NotNull @Positive int totalSeats
) {
}

