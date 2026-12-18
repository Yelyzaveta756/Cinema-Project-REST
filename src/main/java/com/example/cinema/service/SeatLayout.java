package com.example.cinema.service;

import com.example.cinema.model.Seat;
import com.example.cinema.model.Session;

import java.util.List;

public interface SeatLayout {
    List<Seat> createSeats(Session session);
}