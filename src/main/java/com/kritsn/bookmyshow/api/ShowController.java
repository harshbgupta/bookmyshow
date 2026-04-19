package com.kritsn.bookmyshow.api;

import com.kritsn.bookmyshow.service.BrowseService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/shows")
@Validated
public class ShowController {

    private final BrowseService browseService;

    public ShowController(BrowseService browseService) {
        this.browseService = browseService;
    }

    @GetMapping
    public ShowBrowseResponse browseShows(
            @RequestParam @NotBlank String cityCode,
            @RequestParam @NotNull Long movieId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return browseService.browseShows(cityCode.toUpperCase(), movieId, date);
    }
}

