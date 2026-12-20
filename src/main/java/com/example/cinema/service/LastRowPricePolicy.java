package com.example.cinema.service;

import com.example.cinema.model.Seat;
import org.springframework.stereotype.Component;

@Component
public class LastRowPricePolicy {

    private static final int LAST_ROW = 5;
    private static final double SURCHARGE = 1.3;

    public double calculate(Seat seat) {
        double basePrice = seat.getSession().getPrice();
        return seat.getRow() == LAST_ROW ? basePrice * SURCHARGE : basePrice;
    }
}
