package com.kritsn.bookmyshow.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "booking_seats")
public class BookingSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seat_inventory_id", nullable = false)
    private SeatInventory seatInventory;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    protected BookingSeat() {
    }

    public BookingSeat(Booking booking, SeatInventory seatInventory, BigDecimal unitPrice) {
        this.booking = booking;
        this.seatInventory = seatInventory;
        this.unitPrice = unitPrice;
    }

    public Long getId() {
        return id;
    }

    public SeatInventory getSeatInventory() {
        return seatInventory;
    }
}

