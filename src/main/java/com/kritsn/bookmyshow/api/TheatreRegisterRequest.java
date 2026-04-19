package com.kritsn.bookmyshow.api;

import jakarta.validation.constraints.NotBlank;

public record TheatreRegisterRequest(
        @NotBlank String theatreName,
        @NotBlank String cityCode,
        @NotBlank String partnerContactEmail
) {
}

