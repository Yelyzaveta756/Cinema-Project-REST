package com.example.cinema.repository;

import com.example.cinema.model.Session;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemorySessionRepository implements SessionRepository{

    private final List<Session> sessions = new ArrayList<>();
    private long nextId = 1;

    @Override
    public List<Session> findAll() {
        return new ArrayList<>(sessions);
    }

    @Override
    public Session findById(Long id) {
        return sessions.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Session save(Session session) {
        if (session.getId() == null) {
            session.setId(nextId++);
            sessions.add(session);
            return session;
        }
        for (int i = 0; i < sessions.size(); i++) {
            if (sessions.get(i).getId().equals(session.getId())) {
                sessions.set(i, session);
                return session;
            }
        }

        sessions.add(session);
        return session;
    }

    @Override
    public void deleteById(Long id) {
        sessions.removeIf(s -> s.getId().equals(id));
    }
}

