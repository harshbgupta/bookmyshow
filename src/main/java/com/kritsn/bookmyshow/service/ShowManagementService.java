package com.kritsn.bookmyshow.service;

import com.kritsn.bookmyshow.api.CreateShowRequest;
import com.kritsn.bookmyshow.api.CreateShowResponse;
import com.kritsn.bookmyshow.domain.Movie;
import com.kritsn.bookmyshow.domain.SeatInventory;
import com.kritsn.bookmyshow.domain.SeatStatus;
import com.kritsn.bookmyshow.domain.Show;
import com.kritsn.bookmyshow.domain.Theatre;
import com.kritsn.bookmyshow.exception.NotFoundException;
import com.kritsn.bookmyshow.repository.MovieRepository;
import com.kritsn.bookmyshow.repository.SeatInventoryRepository;
import com.kritsn.bookmyshow.repository.ShowRepository;
import com.kritsn.bookmyshow.repository.TheatreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class ShowManagementService {

    private final ShowRepository showRepository;
    private final TheatreRepository theatreRepository;
    private final MovieRepository movieRepository;
    private final SeatInventoryRepository seatInventoryRepository;

    public ShowManagementService(ShowRepository showRepository,
                                 TheatreRepository theatreRepository,
                                 MovieRepository movieRepository,
                                 SeatInventoryRepository seatInventoryRepository) {
        this.showRepository = showRepository;
        this.theatreRepository = theatreRepository;
        this.movieRepository = movieRepository;
        this.seatInventoryRepository = seatInventoryRepository;
    }

    @Transactional
    public CreateShowResponse createShow(CreateShowRequest request) {
        Theatre theatre = theatreRepository.findById(request.theatreId())
                .orElseThrow(() -> new NotFoundException("Theatre not found for id=" + request.theatreId()));

        Movie movie = movieRepository.findById(request.movieId())
                .orElseThrow(() -> new NotFoundException("Movie not found for id=" + request.movieId()));

        Show show = new Show(movie, theatre, request.startTime(), request.basePrice());
        showRepository.save(show);

        // Allocate seats
        allocateSeats(show, request.totalSeats());

        return new CreateShowResponse(
                show.getId(),
                theatre.getId(),
                movie.getId(),
                show.getStartTime(),
                show.getBasePrice(),
                request.totalSeats(),
                "CREATED"
        );
    }

    @Transactional
    public void updateShow(Long showId, CreateShowRequest request) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new NotFoundException("Show not found for id=" + showId));

        Movie movie = movieRepository.findById(request.movieId())
                .orElseThrow(() -> new NotFoundException("Movie not found for id=" + request.movieId()));

        // Simple update (in real scenario, handle seat reallocation)
        // For now, just update basic fields via a method on Show
        // Note: We'd need to add setters or update methods to Show entity
    }

    @Transactional
    public void deleteShow(Long showId) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new NotFoundException("Show not found for id=" + showId));

        // Delete associated seats
        seatInventoryRepository.deleteAll(seatInventoryRepository.findByShowId(showId));

        // Delete show
        showRepository.delete(show);
    }

    private void allocateSeats(Show show, int totalSeats) {
        List<SeatInventory> seats = new ArrayList<>();
        for (int i = 1; i <= totalSeats; i++) {
            seats.add(new SeatInventory(show, "A" + i, SeatStatus.AVAILABLE));
        }
        seatInventoryRepository.saveAll(seats);
    }
}

