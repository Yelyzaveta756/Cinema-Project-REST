package com.example.cinema.repository;

import com.example.cinema.model.Seat;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemorySeatRepository implements SeatRepository {

    private final List<Seat> seats = new ArrayList<>();
    private long nextId = 1;

    @Override
    public List<Seat> findAll() {
        return new ArrayList<>(seats);
    }

    @Override
    public Seat findById(Long id) {
        return seats.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Seat> findBySessionId(Long sessionId) {
        return seats.stream()
                .filter(s -> s.getSession().getId().equals(sessionId))
                .toList();
    }

    @Override
    public Seat save(Seat seat) {
        if (seat.getId() == null) {
            seat.setId(nextId++);
            seats.add(seat);
        }
        return seat;
    }
}
