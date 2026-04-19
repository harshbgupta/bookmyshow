package com.kritsn.bookmyshow.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Service
public class PricingService {

    public PricingBreakup calculatePrice(BigDecimal unitPrice, int ticketCount, LocalDateTime showTime) {
        BigDecimal totalBeforeDiscount = unitPrice.multiply(BigDecimal.valueOf(ticketCount));

        int discountedTickets = ticketCount / 3;
        BigDecimal thirdTicketDiscount = unitPrice
                .multiply(BigDecimal.valueOf(discountedTickets))
                .multiply(new BigDecimal("0.50"));

        BigDecimal amountAfterThirdDiscount = totalBeforeDiscount.subtract(thirdTicketDiscount);

        BigDecimal afternoonDiscount = BigDecimal.ZERO;
        int hour = showTime.getHour();
        if (hour >= 12 && hour < 16) {
            afternoonDiscount = amountAfterThirdDiscount.multiply(new BigDecimal("0.20"));
        }

        BigDecimal totalDiscount = thirdTicketDiscount.add(afternoonDiscount).setScale(2, RoundingMode.HALF_UP);
        BigDecimal totalPayable = totalBeforeDiscount.subtract(totalDiscount).setScale(2, RoundingMode.HALF_UP);

        return new PricingBreakup(
                totalBeforeDiscount.setScale(2, RoundingMode.HALF_UP),
                totalDiscount,
                totalPayable
        );
    }

    public record PricingBreakup(BigDecimal totalBeforeDiscount, BigDecimal totalDiscount, BigDecimal totalPayable) {
    }
}

