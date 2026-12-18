package com.example.cinema.service;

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
    private final PricePolicy pricePolicy;

    public TicketService (TicketRepository ticketRepository, SeatRepository seatRepository, PricePolicy pricePolicy){
        this.ticketRepository = ticketRepository;
        this.seatRepository = seatRepository;
        this.pricePolicy = pricePolicy;
    }

    public Ticket book(Long seatId, String customerName){
        if(customerName == null || customerName.isBlank()){
            throw new IllegalArgumentException("Please enter customer name");
        }
        Seat seat = seatRepository.findById(seatId);
        if(seat == null) {
            throw new IllegalArgumentException("Seat not found");
        }
        if (seat.isBooked()) {
            throw new IllegalStateException("The spot is already reserved.");
        }

        double price = pricePolicy.calculate(seat);
        seat.setBooked(true);
        return ticketRepository.save(new Ticket(null, seat, customerName, price));
    }

    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }

    public void delete(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId);

        if(ticket == null) {
            throw new IllegalArgumentException("Ticket not found");
        }
        ticket.getSeat().setBooked(false);
        ticketRepository.deleteById(ticketId);
    }

}