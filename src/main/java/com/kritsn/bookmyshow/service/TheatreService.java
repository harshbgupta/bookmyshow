package com.kritsn.bookmyshow.service;

import com.kritsn.bookmyshow.api.TheatreRegisterRequest;
import com.kritsn.bookmyshow.api.TheatreRegisterResponse;
import com.kritsn.bookmyshow.domain.City;
import com.kritsn.bookmyshow.domain.Theatre;
import com.kritsn.bookmyshow.exception.NotFoundException;
import com.kritsn.bookmyshow.repository.CityRepository;
import com.kritsn.bookmyshow.repository.TheatreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TheatreService {

    private final CityRepository cityRepository;
    private final TheatreRepository theatreRepository;

    public TheatreService(CityRepository cityRepository, TheatreRepository theatreRepository) {
        this.cityRepository = cityRepository;
        this.theatreRepository = theatreRepository;
    }

    @Transactional
    public TheatreRegisterResponse registerTheatre(TheatreRegisterRequest request) {
        City city = cityRepository.findByCode(request.cityCode())
                .orElseThrow(() -> new NotFoundException("City not found for code=" + request.cityCode()));

        Theatre theatre = new Theatre(request.theatreName(), city);
        theatreRepository.save(theatre);

        return new TheatreRegisterResponse(
                theatre.getId(),
                theatre.getName(),
                city.getCode(),
                "REGISTERED"
        );
    }
}

