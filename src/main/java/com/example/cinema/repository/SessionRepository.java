package com.example.cinema.repository;

import com.example.cinema.model.Session;
import java.util.List;

public interface SessionRepository {
    List<Session> findAll();
    Session findById(Long id);
    Session save(Session session);
    void deleteById(Long id);
}

