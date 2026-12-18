package com.example.cinema.controller;

import com.example.cinema.model.Session;
import com.example.cinema.service.SessionService;
import com.example.cinema.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private SessionService sessionService;

    @Autowired
    private TicketService ticketService;

    // сеанси

    @GetMapping("/sessions")
    public String sessions(Model model) {
        model.addAttribute("sessions", sessionService.findAll());
        return "admin-sessions";
    }

    @GetMapping("/sessions/new")
    public String newSessionForm(Model model) {
        Session session = new Session();
        model.addAttribute("movieSession", session);
        return "session-form";
    }

    @PostMapping("/sessions/new")
    public String createSession(@ModelAttribute("movieSession") Session session) {
        session.setId(null);
        sessionService.save(session);
        return "redirect:/admin/sessions";
    }

    @GetMapping("/sessions/{id}/edit")
    public String editSessionForm(@PathVariable Long id, Model model) {
        Session session = sessionService.findById(id);
        if (session == null) {
            return "redirect:/admin/sessions";
        }
        model.addAttribute("movieSession", session);
        return "session-form";
    }

    @PostMapping("/sessions/{id}/edit")
    public String updateSession(@PathVariable Long id,
                                @ModelAttribute("movieSession") Session session) {
        session.setId(id);
        sessionService.save(session);
        return "redirect:/admin/sessions";
    }

    @PostMapping("/sessions/{id}/delete")
    public String deleteSession(@PathVariable Long id) {
        sessionService.delete(id);
        return "redirect:/admin/sessions";
    }

    // квитки

    @GetMapping("/tickets")
    public String tickets(Model model) {
        model.addAttribute("tickets", ticketService.findAll());
        return "admin-tickets";
    }

    @PostMapping("/tickets/{id}/delete")
    public String deleteTicket(@PathVariable Long id) {
        ticketService.delete(id);
        return "redirect:/admin/tickets";
    }
}