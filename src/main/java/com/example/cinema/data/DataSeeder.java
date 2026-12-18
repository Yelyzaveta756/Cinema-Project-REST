package com.example.cinema.data;

import com.example.cinema.model.Session;
import com.example.cinema.service.SessionService;
import com.example.cinema.service.TicketOrder;
import com.example.cinema.service.TicketService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final SessionService sessionService;
    private final ApplicationContext context;

    public DataSeeder(SessionService sessionService, ApplicationContext context) {
        this.sessionService = sessionService;
        this.context = context;
    }

    @Override
    public void run(String... args) {
        sessionService.save(new Session(null, "Dune", "2026-12-05 18:00", 1, 150));
        sessionService.save(new Session(null, "Batman", "2026-12-05 20:30", 2, 180));
        sessionService.save(new Session(null, "Ebenezer", "2026-12-10 14:45", 5, 200));
        sessionService.save(new Session(null, "Interstellar", "2026-12-11 21:00", 6, 220));

//        example prototype
//        TicketService s1 = context.getBean(TicketService.class);
//        TicketService s2 = context.getBean(TicketService.class);
//        System.out.println("TicketService: " + s1 + " і " + s2);
//        System.out.println("The same object? " + (s1 == s2));
//
//        TicketOrder o1 = context.getBean(TicketOrder.class);
//        TicketOrder o2 = context.getBean(TicketOrder.class);
//        System.out.println("TicketOrder: " + o1 + " і " + o2);
//        System.out.println("The same object? " + (o1 == o2));
    }
}


