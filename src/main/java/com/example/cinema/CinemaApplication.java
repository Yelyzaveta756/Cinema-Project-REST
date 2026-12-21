package com.example.cinema;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
        info = @Info(
                title = "Cinema API",
                version = "1.0",
                description = """
                        REST service for a cinema: viewing sessions, booking tickets and managing the schedule.

                        **Sessions (guest)**: list sessions, view the seats of a session and book a ticket.

                        **Admin**: search sessions with filters and pagination, create, replace, \
                        partially update (JSON Patch, JSON Merge Patch) and delete sessions, view and delete tickets.

                        Errors are returned as `ProblemDetail` objects (RFC 9457).
                        """,
                contact = @Contact(
                        name = "Yelyzaveta Zaichenko",
                        email = "selanta19@gmail.com")
        ),
        servers = @Server(url = "http://localhost:8080", description = "Local server")
)

@SpringBootApplication
public class CinemaApplication {

    public static void main(String[] args) {
        SpringApplication.run(CinemaApplication.class, args);
    }
}