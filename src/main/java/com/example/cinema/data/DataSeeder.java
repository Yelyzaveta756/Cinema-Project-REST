package com.example.cinema.data;

import com.example.cinema.model.Session;
import com.example.cinema.service.SessionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataSeeder implements CommandLineRunner {

    private final SessionService sessionService;

    public DataSeeder(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @Override
    public void run(String... args) {
        sessionService.save(new Session(null, "Dune", LocalDateTime.of(2026, 12, 5, 18, 0), 1, 150.0));
        sessionService.save(new Session(null, "Batman", LocalDateTime.of(2026, 12, 5, 20, 30), 2, 180.0));
        sessionService.save(new Session(null, "Ebenezer", LocalDateTime.of(2026, 12, 10, 14, 45), 5, 200.0));
        sessionService.save(new Session(null, "Interstellar", LocalDateTime.of(2026, 12, 11, 21, 0), 6, 220.0));
    }
}


