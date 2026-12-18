package com.example.cinema.repository;

import com.example.cinema.model.Session;
import com.example.cinema.model.Ticket;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemoryTicketRepository implements TicketRepository{

    private final List<Ticket> tickets = new ArrayList<>();
    private long nextId = 1;

    @Override
    public List<Ticket> findAll() {
        return new ArrayList<>(tickets);
    }

    @Override
    public Ticket findById(Long id) {
        return tickets.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Ticket save(Ticket ticket) {
        ticket.setId(nextId++);
        tickets.add(ticket);
        return ticket;
    }

    @Override
    public void deleteById(Long id) {
        tickets.removeIf(t -> t.getId().equals(id));
    }
}