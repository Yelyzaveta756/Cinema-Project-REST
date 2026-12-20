package com.example.cinema.controller;

import com.example.cinema.controller.api.AdminApi;
import com.example.cinema.controller.dto.PageResponse;
import com.example.cinema.model.Session;
import com.example.cinema.model.Ticket;
import com.example.cinema.service.SessionService;
import com.example.cinema.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
public class AdminController implements AdminApi {

    private final SessionService sessionService;
    private final TicketService ticketService;

    public AdminController(SessionService sessionService, TicketService ticketService) {
        this.sessionService = sessionService;
        this.ticketService = ticketService;
    }

    // get all sessions
    @Override
    public PageResponse<Session> sessions(String movie, Integer hall,
                                          Double minPrice, Double maxPrice,
                                          int page, int size) {
        return sessionService.search(movie, hall, minPrice, maxPrice, page, size);
    }

    // get path dy id for session
    @Override
    public Session getSession(Long id) {
        return sessionService.getOrThrow(id);
    }

    // post path for session
    @Override
    public ResponseEntity<Session> createSession(Session session) {
        Session saved = sessionService.create(session);
        return ResponseEntity
                .created(URI.create("/admin/sessions/" + saved.getId()))
                .body(saved);
    }

    // put path for session
    @Override
    public Session updateSession(Long id, Session session) {
        return sessionService.update(id, session);
    }

    // patch (RFC 7386) path for session
    @Override
    public Session mergePatchSession(Long id, String patch) {
        return sessionService.mergePatch(id, patch);
    }

    // patch (RFC 6902) path for session
    @Override
    public Session jsonPatchSession(Long id, String patch) {
        return sessionService.jsonPatch(id, patch);
    }

    // delete path for session
    @Override
    public ResponseEntity<Void> deleteSession(Long id) {
        sessionService.deleteSession(id);
        return ResponseEntity.noContent().build();
    }

    // get all tickets
    @Override
    public List<Ticket> tickets() {
        return ticketService.findAll();
    }

    // get path by id for ticket
    @Override
    public Ticket getTicket(Long id) {
        return ticketService.getOrThrow(id);
    }

    // delete path for ticket
    @Override
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }
}