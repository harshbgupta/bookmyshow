package com.kritsn.bookmyshow.config;

import com.kritsn.bookmyshow.domain.Booking;
import com.kritsn.bookmyshow.domain.City;
import com.kritsn.bookmyshow.domain.Movie;
import com.kritsn.bookmyshow.domain.SeatInventory;
import com.kritsn.bookmyshow.domain.SeatStatus;
import com.kritsn.bookmyshow.domain.Show;
import com.kritsn.bookmyshow.domain.Theatre;
import com.kritsn.bookmyshow.repository.BookingRepository;
import com.kritsn.bookmyshow.repository.CityRepository;
import com.kritsn.bookmyshow.repository.MovieRepository;
import com.kritsn.bookmyshow.repository.SeatInventoryRepository;
import com.kritsn.bookmyshow.repository.ShowRepository;
import com.kritsn.bookmyshow.repository.TheatreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedData(CityRepository cityRepository,
                               MovieRepository movieRepository,
                               TheatreRepository theatreRepository,
                               ShowRepository showRepository,
                               SeatInventoryRepository seatInventoryRepository,
                               BookingRepository bookingRepository) {
        return args -> {
            if (cityRepository.count() > 0 || bookingRepository.count() > 0) {
                return;
            }

            City bangalore = cityRepository.save(new City("Bangalore", "BLR"));
            City mumbai = cityRepository.save(new City("Mumbai", "MUM"));

            Movie inception = movieRepository.save(new Movie("Inception", "English", "Sci-Fi"));
            Movie bahubali = movieRepository.save(new Movie("Bahubali", "Telugu", "Action"));

            Theatre pvrKoramangala = theatreRepository.save(new Theatre("PVR Koramangala", bangalore));
            Theatre inoxRcity = theatreRepository.save(new Theatre("INOX R City", mumbai));

            LocalDate baseDate = LocalDate.of(2026, 4, 20);

            Show blrAfternoon = showRepository.save(new Show(
                    inception,
                    pvrKoramangala,
                    LocalDateTime.of(baseDate, java.time.LocalTime.of(14, 0)),
                    new BigDecimal("300.00")
            ));

            Show blrEvening = showRepository.save(new Show(
                    inception,
                    pvrKoramangala,
                    LocalDateTime.of(baseDate, java.time.LocalTime.of(19, 0)),
                    new BigDecimal("320.00")
            ));

            Show mumShow = showRepository.save(new Show(
                    bahubali,
                    inoxRcity,
                    LocalDateTime.of(baseDate, java.time.LocalTime.of(18, 30)),
                    new BigDecimal("250.00")
            ));

            seedSeatInventory(seatInventoryRepository, blrAfternoon, 20);
            seedSeatInventory(seatInventoryRepository, blrEvening, 20);
            seedSeatInventory(seatInventoryRepository, mumShow, 20);
        };
    }

    private void seedSeatInventory(SeatInventoryRepository seatInventoryRepository, Show show, int seatCount) {
        List<SeatInventory> inventories = new ArrayList<>();
        for (int i = 1; i <= seatCount; i++) {
            inventories.add(new SeatInventory(show, "A" + i, SeatStatus.AVAILABLE));
        }
        seatInventoryRepository.saveAll(inventories);
    }
}

