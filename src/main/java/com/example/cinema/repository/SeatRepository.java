package com.example.cinema.repository;

import com.example.cinema.model.Seat;
import java.util.List;

public interface SeatRepository {
    List<Seat> findAll();
    Seat findById(Long id);
    List<Seat> findBySessionId(Long sessionId);
    Seat save(Seat seat);
}