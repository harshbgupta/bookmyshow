package com.kritsn.bookmyshow.api;

public record TheatreRegisterResponse(
        Long theatreId,
        String theatreName,
        String cityCode,
        String status
) {
}

