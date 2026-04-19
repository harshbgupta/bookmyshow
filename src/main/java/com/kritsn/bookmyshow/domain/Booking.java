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
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String bookingRef;

    @Column(nullable = false)
    private String userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "show_id", nullable = false)
    private Show show;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalBeforeDiscount;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalDiscount;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPayable;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private String status; // ACTIVE, CANCELLED

    protected Booking() {
    }

    public Booking(String bookingRef, String userId, Show show, BigDecimal totalBeforeDiscount,
                   BigDecimal totalDiscount, BigDecimal totalPayable, LocalDateTime createdAt) {
        this.bookingRef = bookingRef;
        this.userId = userId;
        this.show = show;
        this.totalBeforeDiscount = totalBeforeDiscount;
        this.totalDiscount = totalDiscount;
        this.totalPayable = totalPayable;
        this.createdAt = createdAt;
        this.status = "ACTIVE";
    }

    public Long getId() {
        return id;
    }

    public String getBookingRef() {
        return bookingRef;
    }

    public String getUserId() {
        return userId;
    }

    public Show getShow() {
        return show;
    }

    public BigDecimal getTotalBeforeDiscount() {
        return totalBeforeDiscount;
    }

    public BigDecimal getTotalDiscount() {
        return totalDiscount;
    }

    public BigDecimal getTotalPayable() {
        return totalPayable;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getStatus() {
        return status;
    }

    public void cancel() {
        this.status = "CANCELLED";
    }
}
