package com.example.cinema.service;

import com.example.cinema.model.Seat;

public interface PricePolicy {
    double calculate(Seat seat);
}