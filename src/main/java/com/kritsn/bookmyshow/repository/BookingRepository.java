package com.kritsn.bookmyshow.repository;

import com.kritsn.bookmyshow.domain.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}

