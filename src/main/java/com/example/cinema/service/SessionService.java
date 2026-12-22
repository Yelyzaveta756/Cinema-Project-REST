package com.example.cinema.service;

import com.example.cinema.controller.dto.PageResponse;
import com.example.cinema.exception.BadRequestException;
import com.example.cinema.exception.ResourceNotFoundException;
import com.example.cinema.model.Seat;
import com.example.cinema.model.Session;

import com.example.cinema.repository.SeatRepository;
import com.example.cinema.repository.SessionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class SessionService {

    private SessionRepository sessionRepository;
    private SeatRepository seatRepository;
    private SeatLayout seatLayout;
    private SessionPatcher sessionPatcher;


    @Autowired
    public void setSessionRepository(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    @Autowired
    public void setSessionPatcher(SessionPatcher sessionPatcher) {
        this.sessionPatcher = sessionPatcher;
    }

    @Autowired
    public void setSeatRepository(SeatRepository seatRepository) {
        this.seatRepository  = seatRepository;
    }

    @Autowired
    public void setSeatLayout(SeatLayout seatLayout) {
        this.seatLayout = seatLayout;
    }

    public List<Session> findAll () {
        return sessionRepository.findAll();
    }

    public List<Seat> findSeats (Long sessionId) {
        return seatRepository.findBySessionId(sessionId);
    }

    public Session save(Session session){
        boolean isNew = session.getId() == null;
        Session saved = sessionRepository.save(session);
        if (isNew) {
            seatLayout.createSeats(saved).forEach(seatRepository::save); // seat -> seatRepository.save(seat)
        }
        return saved;
    }

    public void deleteSession(Long id) {
        getOrThrow(id);
        sessionRepository.deleteById(id);
    }

    public Session getOrThrow(Long id) {
        Session session = sessionRepository.findById(id);
        if (session == null) {
            throw new ResourceNotFoundException("Session with id " + id + " not found");
        }
        return session;
    }

    public Session create(Session session) {
        validate(session);
        session.setId(null);
        return save(session);
    }

    public Session update(Long id, Session data) {
        validate(data);
        Session existingSession = getOrThrow(id);
        existingSession.setMovieTitle(data.getMovieTitle());
        existingSession.setStartTime(data.getStartTime());
        existingSession.setHall(data.getHall());
        existingSession.setPrice(data.getPrice());
        return existingSession;
    }

    private void validate(Session s) {
        if (s.getMovieTitle() == null || s.getMovieTitle().isBlank()) {
            throw new BadRequestException("movieTitle must not be empty");
        }
        if (s.getStartTime() == null) {
            throw new BadRequestException("startTime must not be empty");
        }
        if(s.getHall() == null) {
            throw new BadRequestException("hall must not be empty");
        }
        if (s.getHall() < 1 || s.getHall() > 6) {
            throw new BadRequestException("hall must be between 1 and 6");
        }
        if(s.getPrice() == null){
            throw new BadRequestException("price must not be empty");
        }
        if (s.getPrice() <= 0) {
            throw new BadRequestException("price must be positive");
        }
    }

    public PageResponse<Session> search(String movie, Integer hall,
                                        Double minPrice, Double maxPrice,
                                        int page, int size) {
        if (page < 0) {
            throw new BadRequestException("page must be 0 or greater");
        }
        if (size < 1 || size > 100) {
            throw new BadRequestException("size must be between 1 and 100");
        }

        List<Session> filtered = sessionRepository.findAll().stream()
                .filter(s -> movie == null || movie.isBlank()
                        || s.getMovieTitle().toLowerCase().contains(movie.toLowerCase()))
                .filter(s -> hall == null || Objects.equals(s.getHall(), hall))
                .filter(s -> minPrice == null || s.getPrice() >= minPrice)
                .filter(s -> maxPrice == null || s.getPrice() <= maxPrice)
                .toList();

        int from = (int) Math.min((long) page * size, filtered.size());
        int to = Math.min(from + size, filtered.size());
        int totalPages = (int) Math.ceil((double) filtered.size() / size);

        return new PageResponse<>(filtered.subList(from, to), page, size, filtered.size(), totalPages);
    }

    public Session jsonPatch(Long id, String body) {
        Session existing = getOrThrow(id);
        Session patched = sessionPatcher.applyJsonPatch(existing, body);
        validate(patched);
        copyFields(patched, existing);
        return existing;
    }

    public Session mergePatch(Long id, String body) {
        Session existing = getOrThrow(id);
        Session patched = sessionPatcher.applyMergePatch(existing, body);
        validate(patched);
        copyFields(patched, existing);
        return existing;
    }

    private void copyFields(Session from, Session to) {
        to.setMovieTitle(from.getMovieTitle());
        to.setStartTime(from.getStartTime());
        to.setHall(from.getHall());
        to.setPrice(from.getPrice());
    }


}