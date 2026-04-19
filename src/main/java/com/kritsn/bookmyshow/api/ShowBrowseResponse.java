package com.kritsn.bookmyshow.api;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record ShowBrowseResponse(
        Long movieId,
        String cityCode,
        List<TheatreShows> theatres
) {
    public record TheatreShows(
            Long theatreId,
            String theatreName,
            List<ShowSlot> showSlots
    ) {
    }

    public record ShowSlot(
            Long showId,
            LocalDateTime startTime,
            String language,
            String genre,
            BigDecimal basePrice,
            long availableSeats
    ) {
    }
}

