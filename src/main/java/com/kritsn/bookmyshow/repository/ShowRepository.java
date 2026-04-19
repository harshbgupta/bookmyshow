package com.kritsn.bookmyshow.repository;

import com.kritsn.bookmyshow.domain.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {
    List<Show> findByTheatreCityCodeAndMovieIdAndStartTimeBetween(
            String cityCode,
            Long movieId,
            LocalDateTime from,
            LocalDateTime to
    );
}

