package com.kritsn.bookmyshow.api;

import com.kritsn.bookmyshow.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateBookingResponse createBooking(@RequestBody @Valid CreateBookingRequest request) {
        return bookingService.createBooking(request);
    }

    @GetMapping("/{bookingRef}")
    public GetBookingResponse getBooking(@PathVariable String bookingRef) {
        return bookingService.getBooking(bookingRef);
    }

    @PatchMapping("/{bookingRef}/cancel")
    public CancelBookingResponse cancelBooking(@PathVariable String bookingRef) {
        return bookingService.cancelBooking(bookingRef);
    }

    @PostMapping("/bulk")
    @ResponseStatus(HttpStatus.CREATED)
    public BulkBookingResponse bulkBooking(@RequestBody @Valid BulkBookingRequest request) {
        return bookingService.bulkBooking(request);
    }
}

