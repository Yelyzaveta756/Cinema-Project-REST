package com.example.cinema.controller;

import com.example.cinema.controller.api.GuestApi;
import com.example.cinema.controller.dto.BookingRequest;
import com.example.cinema.model.Seat;
import com.example.cinema.model.Session;
import com.example.cinema.model.Ticket;
import com.example.cinema.service.SessionService;
import com.example.cinema.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
public class GuestController implements GuestApi {

    private final SessionService sessionService;
    private final TicketService ticketService;

    public GuestController(SessionService sessionService, TicketService ticketService) {
        this.sessionService = sessionService;
        this.ticketService = ticketService;
    }

    // всі обробки помилок виносяться в сервіси
    // get all sessions
    @Override
    public List<Session> sessions() {
        return sessionService.findAll();
    }

    // get path by id for sessions
    @Override
    public Session getSession(Long id) {
        return sessionService.getOrThrow(id);
    }

    // get all seats in current session
    @Override
    public List<Seat> getSeats(Long id) {
        sessionService.getOrThrow(id);
        return sessionService.findSeats(id);
    }

    // post path for sessions
    @Override
    public ResponseEntity<Ticket> book(Long id, BookingRequest request) {
        Ticket ticket = ticketService.book(id, request.getSeatId(), request.getCustomerName());
        return ResponseEntity
                .created(URI.create("/tickets/" + ticket.getId()))
                .body(ticket);
    }

}