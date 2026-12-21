package com.example.cinema.service;

import com.example.cinema.exception.BadRequestException;
import com.example.cinema.exception.ConflictException;
import com.example.cinema.exception.ResourceNotFoundException;
import com.example.cinema.model.Seat;
import com.example.cinema.model.Ticket;
import com.example.cinema.repository.SeatRepository;
import com.example.cinema.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final SeatRepository seatRepository;
    private final LastRowPricePolicy pricePolicy;
    private final SessionService sessionService;

    public TicketService (TicketRepository ticketRepository, SeatRepository seatRepository, LastRowPricePolicy pricePolicy, SessionService sessionService){
        this.ticketRepository = ticketRepository;
        this.seatRepository = seatRepository;
        this.pricePolicy = pricePolicy;
        this.sessionService = sessionService;
    }

    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }

    public Ticket book(Long sessionId, Long seatId, String customerName) {

        sessionService.getOrThrow(sessionId);

        if (seatId == null) {
            throw new BadRequestException("Seat ID is required");
        }
        if (customerName == null || customerName.isBlank()) {
            throw new BadRequestException("Please enter customer name");
        }

        Seat seat = seatRepository.findById(seatId);
        if (seat == null) {
            throw new ResourceNotFoundException("Seat with id " + seatId + " not found");
        }
        if (!seat.getSession().getId().equals(sessionId)) {
            throw new BadRequestException("Seat does not belong to this session");
        }
        if (seat.isBooked()) {
            throw new ConflictException("The seat is already reserved, please choose another");
        }

        double price = pricePolicy.calculate(seat);
        seat.setBooked(true);
        return ticketRepository.save(new Ticket(null, seat, customerName, price));
    }

    public Ticket getOrThrow(Long id) {
        Ticket ticket = ticketRepository.findById(id);
        if (ticket == null) {
            throw new ResourceNotFoundException("Ticket with id " + id + " not found");
        }
        return ticket;
    }

    public void deleteTicket(Long ticketId) {
        Ticket ticket = getOrThrow(ticketId);
        ticket.getSeat().setBooked(false);
        ticketRepository.deleteById(ticketId);
    }

}