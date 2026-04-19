package com.kritsn.bookmyshow.service;

import com.kritsn.bookmyshow.api.CreateBookingRequest;
import com.kritsn.bookmyshow.api.CreateBookingResponse;
import com.kritsn.bookmyshow.api.CancelBookingResponse;
import com.kritsn.bookmyshow.api.GetBookingResponse;
import com.kritsn.bookmyshow.api.BulkBookingRequest;
import com.kritsn.bookmyshow.api.BulkBookingResponse;
import com.kritsn.bookmyshow.domain.Booking;
import com.kritsn.bookmyshow.domain.BookingSeat;
import com.kritsn.bookmyshow.domain.SeatInventory;
import com.kritsn.bookmyshow.domain.SeatStatus;
import com.kritsn.bookmyshow.domain.Show;
import com.kritsn.bookmyshow.exception.BookingConflictException;
import com.kritsn.bookmyshow.exception.NotFoundException;
import com.kritsn.bookmyshow.repository.BookingRepository;
import com.kritsn.bookmyshow.repository.BookingSeatRepository;
import com.kritsn.bookmyshow.repository.SeatInventoryRepository;
import com.kritsn.bookmyshow.repository.ShowRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private final ShowRepository showRepository;
    private final SeatInventoryRepository seatInventoryRepository;
    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final PricingService pricingService;

    public BookingService(ShowRepository showRepository,
                          SeatInventoryRepository seatInventoryRepository,
                          BookingRepository bookingRepository,
                          BookingSeatRepository bookingSeatRepository,
                          PricingService pricingService) {
        this.showRepository = showRepository;
        this.seatInventoryRepository = seatInventoryRepository;
        this.bookingRepository = bookingRepository;
        this.bookingSeatRepository = bookingSeatRepository;
        this.pricingService = pricingService;
    }

    @Transactional
    public CreateBookingResponse createBooking(CreateBookingRequest request) {
        Show show = showRepository.findById(request.showId())
                .orElseThrow(() -> new NotFoundException("Show not found for id=" + request.showId()));

        List<String> normalizedSeats = request.seatNumbers().stream()
                .map(String::trim)
                .map(String::toUpperCase)
                .distinct()
                .toList();

        List<SeatInventory> seatRows = seatInventoryRepository.lockSeatsByShowAndNumbers(show.getId(), normalizedSeats);
        if (seatRows.size() != normalizedSeats.size()) {
            throw new NotFoundException("One or more seats are invalid for this show");
        }

        Set<String> alreadyBooked = seatRows.stream()
                .filter(seat -> seat.getStatus() == SeatStatus.BOOKED)
                .map(SeatInventory::getSeatNumber)
                .collect(Collectors.toSet());

        if (!alreadyBooked.isEmpty()) {
            throw new BookingConflictException("Seats already booked: " + alreadyBooked);
        }

        seatRows.forEach(SeatInventory::markBooked);

        PricingService.PricingBreakup price = pricingService.calculatePrice(
                show.getBasePrice(),
                normalizedSeats.size(),
                show.getStartTime()
        );

        Booking booking = new Booking(
                "BMS-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase(),
                request.userId(),
                show,
                price.totalBeforeDiscount(),
                price.totalDiscount(),
                price.totalPayable(),
                LocalDateTime.now()
        );
        bookingRepository.save(booking);

        List<BookingSeat> bookingSeats = seatRows.stream()
                .map(seat -> new BookingSeat(booking, seat, show.getBasePrice()))
                .toList();
        bookingSeatRepository.saveAll(bookingSeats);

        return new CreateBookingResponse(
                booking.getBookingRef(),
                show.getId(),
                normalizedSeats,
                booking.getTotalBeforeDiscount(),
                booking.getTotalDiscount(),
                booking.getTotalPayable()
        );
    }

    @Transactional
    public GetBookingResponse getBooking(String bookingRef) {
        Booking booking = bookingRepository.findByBookingRef(bookingRef)
                .orElseThrow(() -> new NotFoundException("Booking not found: " + bookingRef));

        Show show = booking.getShow();
        List<String> seatNumbers = bookingSeatRepository.findByBookingId(booking.getId())
                .stream()
                .map(bs -> bs.getSeatInventory().getSeatNumber())
                .toList();

        return new GetBookingResponse(
                booking.getBookingRef(),
                booking.getUserId(),
                show.getId(),
                show.getMovie().getTitle(),
                show.getTheatre().getName(),
                show.getStartTime(),
                seatNumbers,
                booking.getTotalBeforeDiscount(),
                booking.getTotalDiscount(),
                booking.getTotalPayable(),
                booking.getStatus(),
                booking.getCreatedAt()
        );
    }

    @Transactional
    public CancelBookingResponse cancelBooking(String bookingRef) {
        Booking booking = bookingRepository.findByBookingRef(bookingRef)
                .orElseThrow(() -> new NotFoundException("Booking not found: " + bookingRef));

        if ("CANCELLED".equals(booking.getStatus())) {
            throw new BookingConflictException("Booking already cancelled");
        }

        // Release seats
        List<BookingSeat> bookingSeats = bookingSeatRepository.findByBookingId(booking.getId());
        bookingSeats.forEach(bs -> {
            SeatInventory seat = bs.getSeatInventory();
            seat.markAvailable(); // Need to add this method
            seatInventoryRepository.save(seat);
        });

        // Cancel booking
        booking.cancel();
        bookingRepository.save(booking);

        return new CancelBookingResponse(
                booking.getBookingRef(),
                booking.getStatus(),
                booking.getTotalPayable(),
                "Booking cancelled successfully. Refund will be processed within 5-7 business days."
        );
    }

    @Transactional
    public BulkBookingResponse bulkBooking(BulkBookingRequest request) {
        int totalRequested = request.bookings().size();
        int successCount = 0;
        int failureCount = 0;
        List<BulkBookingResponse.BookingResult> results = new java.util.ArrayList<>();

        for (CreateBookingRequest bookingReq : request.bookings()) {
            try {
                CreateBookingResponse response = createBooking(bookingReq);
                results.add(new BulkBookingResponse.BookingResult(
                        response.bookingRef(),
                        "SUCCESS",
                        "Booking created successfully"
                ));
                successCount++;
            } catch (Exception e) {
                failureCount++;
                results.add(new BulkBookingResponse.BookingResult(
                        "N/A",
                        "FAILED",
                        e.getMessage()
                ));
            }
        }

        return new BulkBookingResponse(totalRequested, successCount, failureCount, results);
    }
}

