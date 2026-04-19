package com.kritsn.bookmyshow.repository;

import com.kritsn.bookmyshow.domain.BookingSeat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingSeatRepository extends JpaRepository<BookingSeat, Long> {
}

