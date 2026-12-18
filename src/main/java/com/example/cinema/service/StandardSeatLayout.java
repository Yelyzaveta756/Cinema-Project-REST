package com.example.cinema.service;

import com.example.cinema.model.Seat;
import com.example.cinema.model.Session;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class StandardSeatLayout implements SeatLayout {

    private static final int ROWS_COUNT = 5;
    private static final int SEATS_PER_ROW = 10;

    @Override
    public List<Seat> createSeats(Session session) {
        List<Seat> seats = new ArrayList<>();
        for (int row = 1; row <= ROWS_COUNT; row++) {
            for (int number = 1; number <= SEATS_PER_ROW; number++) {
                seats.add(new Seat(null, session, row, number, false));
            }
        }
        return seats;
    }
}