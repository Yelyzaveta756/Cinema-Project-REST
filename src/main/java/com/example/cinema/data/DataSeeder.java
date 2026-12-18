package com.example.cinema.data;

import com.example.cinema.model.Session;
import com.example.cinema.service.SessionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final SessionService sessionService;

    public DataSeeder(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @Override
    public void run(String... args) {
        sessionService.save(new Session(null, "Dune", "2026-12-05 18:00", 1, 150));
        sessionService.save(new Session(null, "Batman", "2026-12-05 20:30", 2, 180));
        sessionService.save(new Session(null, "Ebenezer", "2026-12-10 14:45", 5, 200));
        sessionService.save(new Session(null, "Interstellar", "2026-12-11 21:00", 6, 220));
    }
}


