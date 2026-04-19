package com.kritsn.bookmyshow.repository;

import com.kritsn.bookmyshow.domain.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}

