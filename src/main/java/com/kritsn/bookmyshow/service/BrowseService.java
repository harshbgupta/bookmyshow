package com.kritsn.bookmyshow.service;

import com.kritsn.bookmyshow.api.ShowBrowseResponse;
import com.kritsn.bookmyshow.domain.SeatStatus;
import com.kritsn.bookmyshow.domain.Show;
import com.kritsn.bookmyshow.repository.SeatInventoryRepository;
import com.kritsn.bookmyshow.repository.ShowRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class BrowseService {

    private final ShowRepository showRepository;
    private final SeatInventoryRepository seatInventoryRepository;

    public BrowseService(ShowRepository showRepository, SeatInventoryRepository seatInventoryRepository) {
        this.showRepository = showRepository;
        this.seatInventoryRepository = seatInventoryRepository;
    }

    public ShowBrowseResponse browseShows(String cityCode, Long movieId, LocalDate date) {
        LocalDateTime from = date.atStartOfDay();
        LocalDateTime to = date.plusDays(1).atStartOfDay();

        List<Show> shows = showRepository.findByTheatreCityCodeAndMovieIdAndStartTimeBetween(cityCode, movieId, from, to);

        Map<Long, ShowBrowseResponse.TheatreShows> grouped = new LinkedHashMap<>();
        for (Show show : shows) {
            long available = seatInventoryRepository.countByShowIdAndStatus(show.getId(), SeatStatus.AVAILABLE);
            ShowBrowseResponse.ShowSlot slot = new ShowBrowseResponse.ShowSlot(
                    show.getId(),
                    show.getStartTime(),
                    show.getMovie().getLanguage(),
                    show.getMovie().getGenre(),
                    show.getBasePrice(),
                    available
            );

            grouped.compute(show.getTheatre().getId(), (id, existing) -> {
                if (existing == null) {
                    List<ShowBrowseResponse.ShowSlot> slots = new ArrayList<>();
                    slots.add(slot);
                    return new ShowBrowseResponse.TheatreShows(show.getTheatre().getId(), show.getTheatre().getName(), slots);
                }
                existing.showSlots().add(slot);
                return existing;
            });
        }

        return new ShowBrowseResponse(movieId, cityCode, List.copyOf(grouped.values()));
    }
}

