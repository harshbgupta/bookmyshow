package com.kritsn.bookmyshow.repository;

import com.kritsn.bookmyshow.domain.SeatInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;
import java.util.List;

public interface SeatInventoryRepository extends JpaRepository<SeatInventory, Long> {

    long countByShowIdAndStatus(Long showId, com.kritsn.bookmyshow.domain.SeatStatus status);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            select s from SeatInventory s
            where s.show.id = :showId
            and s.seatNumber in :seatNumbers
            """)
    List<SeatInventory> lockSeatsByShowAndNumbers(
            @Param("showId") Long showId,
            @Param("seatNumbers") List<String> seatNumbers
    );

    List<SeatInventory> findByShowId(Long showId);
}

