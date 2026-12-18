package com.example.cinema.service;

import com.example.cinema.model.Seat;
import com.example.cinema.model.Session;

import com.example.cinema.repository.SeatRepository;
import com.example.cinema.repository.SessionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SessionService {

    private SessionRepository sessionRepository;
    private SeatRepository seatRepository;
    private SeatLayout seatLayout;

    @Autowired
    public void setSessionRepository(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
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

    public Session findById (Long id) {
        return sessionRepository.findById(id);
    }

    public List<Seat> findSeats (Long sessionId) {
        return seatRepository.findBySessionId(sessionId);
    }


    public Session save(Session session){
        boolean isNew = session.getId() == null;
        Session saved = sessionRepository.save(session);
        if (isNew) {
            seatLayout.createSeats(saved).forEach(seatRepository::save);
        }
        return saved;
    }

    public void delete(Long id) {
        sessionRepository.deleteById(id);
    }


}