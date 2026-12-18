package com.example.cinema.repository;

import com.example.cinema.model.Ticket;
import java.util.List;

public interface TicketRepository {
    List<Ticket> findAll();
    Ticket findById(Long id);
    Ticket save(Ticket ticket);
    void deleteById(Long id);
}
