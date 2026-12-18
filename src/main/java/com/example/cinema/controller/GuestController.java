package com.example.cinema.controller;

import com.example.cinema.model.Session;
import com.example.cinema.model.Ticket;
import com.example.cinema.service.SessionService;
import com.example.cinema.service.TicketOrder;
import com.example.cinema.service.TicketService;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class GuestController {

    @Autowired
    private SessionService sessionService;

    @Autowired
    private TicketService ticketService;

    @Autowired
    private ObjectProvider<TicketOrder> orderProvider;

    @GetMapping("/")
    public String home() {
        return "redirect:/sessions";
    }

    @GetMapping("/sessions")
    public String sessions(Model model) {
        model.addAttribute("sessions", sessionService.findAll());
        return "sessions";
    }

    @GetMapping("/sessions/{id}")
    public String sessionDetails(@PathVariable Long id, Model model) {
        Session session = sessionService.findById(id);
        if (session == null) {
            return "redirect:/sessions";
        }
        model.addAttribute("movieSession", session);
        model.addAttribute("seats", sessionService.findSeats(id));
        return "session-details";
    }

    @PostMapping("/sessions/{id}/book")
    public String book(@PathVariable Long id,
                       @RequestParam(required = false) Long seatId,
                       @RequestParam String customerName,
                       RedirectAttributes redirect) {
        if (seatId == null) {
            redirect.addFlashAttribute("error", "Choose a seat!");
            redirect.addFlashAttribute("customerName", customerName);
            return "redirect:/sessions/" + id;
        }

        TicketOrder order = orderProvider.getObject();   // prototype object
        order.setSeatId(seatId);
        order.setCustomerName(customerName);

        try {
            Ticket ticket = ticketService.book(order.getSeatId(), order.getCustomerName());
            redirect.addFlashAttribute("message",
                    "Ticket №" + ticket.getId() + " issued. Price: " + ticket.getPrice());
        } catch (RuntimeException e) {
            redirect.addFlashAttribute("error", e.getMessage());
            redirect.addFlashAttribute("customerName", customerName);
        }
        return "redirect:/sessions/" + id;
    }
}